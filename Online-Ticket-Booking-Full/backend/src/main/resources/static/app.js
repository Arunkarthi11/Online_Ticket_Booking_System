const API = '/api';
const el = id => document.getElementById(id);
let token = localStorage.getItem('token');
let username = localStorage.getItem('username');
async function api(path, opts={}){
  opts.headers = opts.headers || {};
  if(token) opts.headers['Authorization']='Bearer '+token;
  const res = await fetch(API+path, opts);
  try{ return {ok:res.ok, body: await res.json()}; }catch(e){ return {ok:res.ok, body:null}; }
}
async function init(){
  el('btnRegister').onclick = async ()=>{
    const u=el('username').value, p=el('password').value;
    const r = await api('/register',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({username:u,password:p})});
    el('authMsg').innerText = r.ok? 'Registered, please login' : (r.body?.error||'Register failed');
  };
  el('btnLogin').onclick = async ()=>{
    const u=el('username').value, p=el('password').value;
    const r = await api('/login',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({username:u,password:p})});
    if(!r.ok){ el('authMsg').innerText = r.body?.error || 'Login failed'; return;}
    token = r.body.token; username = r.body.username; localStorage.setItem('token', token); localStorage.setItem('username', username);
    el('authMsg').innerText = 'Logged in as '+username; loadEvents(); loadBookings();
  };
  await loadEvents();
}
async function loadEvents(){
  const r = await api('/events');
  const list = (r.ok && r.body)? r.body : [];
  const container = el('eventsList'); container.innerHTML='';
  list.forEach(ev=>{
    const d = document.createElement('div'); d.className='card';
    d.innerHTML = `<img src='${ev.image}' style='width:100%;height:140px;object-fit:cover;border-radius:8px'/><h3>${ev.title}</h3><p>Seats: ${ev.totalSeats} • ₹${ev.price}</p><div><input id='seat_${ev.id}' placeholder='Seat no' style='width:80px;padding:6px'/> <button onclick='book(${ev.id})'>Book</button></div><div id='info_${ev.id}'></div>`;
    container.appendChild(d);
  });
}
async function book(eventId){
  const seatEl = document.getElementById('seat_'+eventId); const seat = parseInt(seatEl.value);
  if(!seat){ alert('Enter seat'); return; }
  const r = await api('/book',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({eventId,seat})});
  if(r.ok && r.body.ok){ document.getElementById('notif')?.play(); alert('Booked! Ticket: '+JSON.stringify(r.body.ticket)); loadBookings(); }
  else alert('Booking failed: '+(r.body?.error||'unknown'));
}
async function loadBookings(){ if(!token) return; const r = await api('/bookings'); if(!r.ok) return; const b = r.body.bookings || []; const elb = document.getElementById('myBookings'); if(!elb){ const sec=document.createElement('section'); sec.className='container'; sec.innerHTML='<h2>My Bookings</h2><div id="myBookings"></div>'; document.body.appendChild(sec); } document.getElementById('myBookings').innerHTML = b.length? b.map(x=>`<div class='card'>${x.event.title} | Seat: ${x.seatNumber}</div>`).join('') : 'No bookings'; }
window.addEventListener('load', init);
