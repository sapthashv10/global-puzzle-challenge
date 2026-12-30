import React,{useEffect,useState} from 'react';
import {Brain, Trophy, Zap, Flame, Shield, LayoutDashboard, Gamepad2, Crown, CalendarDays, LogIn, LogOut, Menu, X, Star, Target, Clock3, Sparkles, BarChart3, Plus, Trash2} from 'lucide-react';
import {get,post,remove} from './api';

const categories=[
 {name:'Sudoku',type:'SUDOKU',icon:'▦',desc:'Train your number logic',color:'violet'},
 {name:'Word Puzzle',type:'WORD',icon:'Aa',desc:'Unscramble and discover',color:'cyan'},
 {name:'Number Puzzle',type:'NUMBER',icon:'123',desc:'Challenge your maths',color:'orange'},
 {name:'Memory Match',type:'MEMORY',icon:'◈',desc:'Remember every move',color:'pink'},
 {name:'Logic Puzzle',type:'LOGIC',icon:'◇',desc:'Think beyond the obvious',color:'green'},
 {name:'Pattern Recognition',type:'PATTERN',icon:'⌘',desc:'Find the hidden sequence',color:'blue'},
 {name:'Brain Teasers',type:'BRAIN',icon:'✳',desc:'A fresh mental workout',color:'yellow'}
];
function App(){
 const [auth,setAuth]=useState(()=>{try{return JSON.parse(localStorage.getItem('gpc-auth'))}catch{return null}});
 const [tab,setTab]=useState('Overview'),[puzzles,setPuzzles]=useState([]),[board,setBoard]=useState([]),[daily,setDaily]=useState(null);
 const [selected,setSelected]=useState(null),[answer,setAnswer]=useState(''),[notice,setNotice]=useState(''),[busy,setBusy]=useState(false);
 const [showAuth,setShowAuth]=useState(false),[register,setRegister]=useState(false),[form,setForm]=useState({username:'',email:'',password:''});
 const [stats,setStats]=useState(null),[menu,setMenu]=useState(false);
 const isAdmin=auth?.username==='admin';
 const refresh=async()=>{
   try{setPuzzles(await get('/api/puzzles'));setBoard(await get('/api/leaderboard'));setDaily(await get('/api/daily-challenges/today'));if(auth){try{setStats(await get('/api/admin/stats',auth))}catch{setStats(null)}}}catch(e){setNotice('Backend not connected. Start Spring Boot using the README instructions.')}
 };
 useEffect(()=>{refresh()},[auth]);
 const signIn=async()=>{
   try{await get('/api/auth/me',{username:form.username,password:form.password});const a={username:form.username,password:form.password};setAuth(a);localStorage.setItem('gpc-auth',JSON.stringify(a));setShowAuth(false);setNotice('Welcome back, '+a.username+'!');}
   catch{setNotice('Login failed. Check your credentials or register first.')}
 };
 const signUp=async()=>{
   try{await post('/api/auth/register',form);setNotice('Account created! Sign in with your new credentials.');setRegister(false);}
   catch(e){setNotice('Registration failed: '+e.message)}
 };
 const play=(p)=>{setSelected(p);setAnswer('');setTab('Play');};
 const submit=async()=>{
   if(!auth){setShowAuth(true);return}
   if(!selected)return;
   setBusy(true);
   try{const r=await post('/api/games/submit',{puzzleId:selected.id,answer,durationSeconds:45},auth);setNotice(`${r.message} +${r.score} points`);refresh();}
   catch(e){setNotice('Could not submit: '+e.message)}
   setBusy(false);
 };
 const dailyAttempt=async()=>{
   if(!auth){setShowAuth(true);return}
   try{const r=await post(`/api/daily-challenges/${daily.id}/attempts`,{answer},auth);setNotice(r.correct?`Daily challenge complete! +${r.score} points`:'Not quite. Better luck next time.');refresh();}
   catch(e){setNotice(e.message)}
 };
 const logout=()=>{setAuth(null);localStorage.removeItem('gpc-auth');setNotice('You have signed out.');};
 const nav=[['Overview',LayoutDashboard],['Explore Puzzles',Gamepad2],['Daily Challenge',CalendarDays],['Leaderboard',Trophy],['Achievements',Crown],...(isAdmin?[['Admin Panel',Shield]]:[])];
 const filtered=tab==='Explore Puzzles'?puzzles:puzzles;
 return <div className="app-shell">
  <aside className={`sidebar ${menu?'open':''}`}>
   <div className="brand"><div className="brand-mark"><Brain size={23}/></div><div><b>PUZZLE<span>VERSE</span></b><small>GLOBAL CHALLENGE</small></div><button className="mobile-close" onClick={()=>setMenu(false)}><X/></button></div>
   <div className="side-label">WORKSPACE</div>
   {nav.map(([n,I])=><button key={n} className={`nav-item ${tab===n?'active':''}`} onClick={()=>{setTab(n);setMenu(false)}}><I size={18}/>{n}{n==='Leaderboard'&&<span className="nav-dot"/>}</button>)}
   <div className="side-bottom"><div className="upgrade"><Sparkles size={18}/><b>Keep your mind sharp</b><p>One challenge a day. A stronger mind every day.</p><button onClick={()=>setTab('Daily Challenge')}>Try today's puzzle ↗</button></div><div className="side-foot">© 2026 PUZZLEVERSE <span>v1.0</span></div></div>
  </aside>
  <main className="main">
   <header className="topbar"><button className="hamb" onClick={()=>setMenu(true)}><Menu/></button><div className="crumb">Workspace <span>/</span> <b>{tab}</b></div><div className="top-actions"><span className="live"><i/> LIVE ARENA</span>{auth?<><div className="avatar">{auth.username[0].toUpperCase()}</div><div className="user-name">{auth.username}<small>Player</small></div><button className="icon-btn" title="Sign out" onClick={logout}><LogOut size={17}/></button></>:<button className="primary small" onClick={()=>setShowAuth(true)}><LogIn size={16}/> Sign in</button>}</div></header>
   <div className="content">
    {notice&&<div className="notice" onClick={()=>setNotice('')}>{notice}<button>×</button></div>}
    {tab==='Overview'&&<><div className="hero"><div className="hero-copy"><div className="eyebrow"><span/> THE WORLD IS YOUR PLAYGROUND</div><h1>Think sharp.<br/><em>Play smarter.</em></h1><p>Challenge your mind with puzzles built to test your logic, memory and creativity. Your next personal best starts here.</p><button className="primary" onClick={()=>setTab('Explore Puzzles')}>Explore challenges <span>↗</span></button></div><div className="hero-art"><div className="orbit o1"/><div className="orbit o2"/><div className="hero-cube">✦</div><div className="float-card fc1"><Zap size={15}/> +150 XP</div><div className="float-card fc2"><Trophy size={16}/> TOP PLAYER</div><div className="mini-grid">{['2','8','4','1','7','3','9','5','6'].map((x,i)=><span key={i}>{x}</span>)}</div></div></div>
     <div className="section-head"><div><div className="eyebrow muted">YOUR ARENA</div><h2>Player overview</h2></div><span className="updated">Updated just now</span></div>
     <div className="stats-grid"><Stat icon={Zap} label="TOTAL XP" value={auth?'Sign in to view':'—'} color="orange"/><Stat icon={Trophy} label="GLOBAL RANK" value={board.length?'#'+(board.findIndex(x=>x.username===auth?.username)+1||'—'):'—'} color="purple"/><Stat icon={Target} label="PUZZLES AVAILABLE" value={puzzles.length} color="cyan"/><Stat icon={Flame} label="DAILY STREAK" value="Start today" color="pink"/></div>
     <div className="section-head"><div><div className="eyebrow muted">PICK YOUR BATTLE</div><h2>Explore categories</h2></div><button className="text-btn" onClick={()=>setTab('Explore Puzzles')}>View all puzzles ↗</button></div>
     <div className="category-grid">{categories.slice(0,4).map(c=><Category key={c.name} c={c} onClick={()=>setTab('Explore Puzzles')}/>)}</div>
    </>}
    {tab==='Explore Puzzles'&&<><div className="page-intro"><div className="eyebrow muted">CHOOSE YOUR CHALLENGE</div><h1>Explore <em>puzzles.</em></h1><p>Pick a category, choose your difficulty and put your brain to work.</p></div><div className="category-grid all-cats">{categories.map(c=><Category key={c.name} c={c} onClick={()=>{const p=puzzles.find(x=>x.category===c.type);if(p)play(p);else setNotice('More puzzles in this category can be added by the administrator.')}}/>)}</div><div className="section-head"><div><div className="eyebrow muted">AVAILABLE NOW</div><h2>Featured challenges</h2></div><span className="updated">{puzzles.length} puzzles</span></div><div className="puzzle-list">{puzzles.map(p=><div className="puzzle-row" key={p.id}><div className="puzzle-icon"><Brain/></div><div className="puzzle-info"><b>{p.title}</b><small>{p.category} · {p.difficulty}</small></div><span className="xp">+{p.basePoints} XP</span><button className="outline-btn" onClick={()=>play(p)}>Play now ↗</button></div>)}</div></>}
    {tab==='Play'&&<><button className="back-btn" onClick={()=>setTab('Explore Puzzles')}>← Back to puzzles</button><div className="game-card"><div className="eyebrow">CHALLENGE IN PROGRESS</div><h1>{selected?.title}</h1><div className="game-meta"><span>{selected?.category}</span><span>{selected?.difficulty}</span><span>+{selected?.basePoints} XP</span></div><div className="question">{selected?.prompt}</div><label className="field-label">YOUR ANSWER</label><input className="answer-input" value={answer} onChange={e=>setAnswer(e.target.value)} placeholder="Type your answer here..." onKeyDown={e=>e.key==='Enter'&&submit()}/><button className="primary" disabled={!answer.trim()||busy} onClick={submit}>{busy?'Checking...':'Submit answer →'}</button><p className="hint">Tip: Take your time and think it through. Accuracy matters!</p></div></>}
    {tab==='Daily Challenge'&&<><div className="page-intro"><div className="eyebrow muted">A NEW TEST EVERY DAY</div><h1>Daily <em>challenge.</em></h1><p>One special puzzle. Bonus points. Can you solve it?</p></div>{daily?<div className="daily-card"><div className="daily-badge"><CalendarDays/> TODAY'S CHALLENGE</div><h2>{daily.title}</h2><p>{daily.prompt}</p><div className="game-meta"><span>{daily.category}</span><span>{daily.difficulty}</span><span>+{daily.bonusPoints} BONUS XP</span></div><input className="answer-input" value={answer} onChange={e=>setAnswer(e.target.value)} placeholder="Enter your answer"/><button className="primary" onClick={dailyAttempt}>Submit daily answer →</button></div>:<div className="empty">No daily challenge has been seeded for today. Restart the backend dev profile.</div>}</>}
    {tab==='Leaderboard'&&<><div className="page-intro"><div className="eyebrow muted">THE GLOBAL ARENA</div><h1>Hall of <em>legends.</em></h1><p>Every point counts. Every puzzle moves you up.</p></div><div className="leader-card"><div className="leader-head"><Trophy/> TOP PLAYERS <span>ALL TIME</span></div>{board.map((p,i)=><div className={`leader-row ${p.username===auth?.username?'me':''}`} key={p.username}><b className="rank">{String(i+1).padStart(2,'0')}</b><div className="avatar">{p.username[0].toUpperCase()}</div><b>{p.username}</b><span className="leader-xp">{p.points.toLocaleString()} XP</span>{i===0?<Crown className="crown"/>:null}</div>)}{!board.length&&<div className="empty">No scores yet. Be the first to play!</div>}</div></>}
    {tab==='Achievements'&&<><div className="page-intro"><div className="eyebrow muted">MILESTONES & REWARDS</div><h1>Earn your <em>stripes.</em></h1><p>Achievements recognize your progress as you play.</p></div><div className="achievement-grid"><div className="achievement"><div className="ach-icon"><Star/></div><b>First Steps</b><p>Complete your first puzzle.</p><span>FIRST_SOLVE · +25 XP reward</span></div><div className="achievement locked"><div className="ach-icon"><Crown/></div><b>Rising Champion</b><p>Reach the top 10 leaderboard.</p><span>COMING SOON</span></div><div className="achievement locked"><div className="ach-icon"><Flame/></div><b>On Fire</b><p>Complete challenges for 7 days.</p><span>COMING SOON</span></div></div></>}
    {tab==='Admin Panel'&&<><div className="page-intro"><div className="eyebrow muted">CONTROL CENTER</div><h1>Admin <em>overview.</em></h1><p>Manage the puzzle experience and monitor platform activity.</p></div><div className="stats-grid"><Stat icon={Target} label="REGISTERED USERS" value={stats?.users??'—'} color="orange"/><Stat icon={Brain} label="PUZZLES" value={stats?.puzzles??'—'} color="purple"/><Stat icon={BarChart3} label="GAME SESSIONS" value={stats?.gameSessions??'—'} color="cyan"/></div><AdminForm auth={auth} onDone={refresh} onNotice={setNotice}/></>}
   </div>
  </main>
  {showAuth&&<div className="modal-backdrop"><div className="auth-modal"><button className="modal-x" onClick={()=>setShowAuth(false)}>×</button><div className="brand-mark"><Brain/></div><h2>{register?'Create your account':'Welcome back'}</h2><p>{register?'Join the global puzzle arena.':'Sign in and continue your streak.'}</p><input placeholder="Username" value={form.username} onChange={e=>setForm({...form,username:e.target.value})}/>{register&&<input placeholder="Email address" value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/>}<input type="password" placeholder="Password (8+ characters)" value={form.password} onChange={e=>setForm({...form,password:e.target.value})}/><button className="primary full" onClick={register?signUp:signIn}>{register?'Create account':'Sign in'} →</button><button className="switch-auth" onClick={()=>setRegister(!register)}>{register?'Already have an account? Sign in':'New here? Create an account'}</button></div></div>}
 </div>
}
function Stat({icon:I,label,value,color}){return <div className="stat"><div className={'stat-icon '+color}><I size={19}/></div><div><small>{label}</small><b>{value}</b></div><span className="stat-glow"/></div>}
function Category({c,onClick}){return <button className="category" onClick={onClick}><div className={'cat-icon '+c.color}>{c.icon}</div><b>{c.name}</b><p>{c.desc}</p><span className="cat-arrow">↗</span></button>}
function AdminForm({auth,onDone,onNotice}){const [f,setF]=useState({title:'',category:'LOGIC',difficulty:'EASY',prompt:'',answer:'',basePoints:100});const add=async()=>{try{await post('/api/admin/puzzles',f,auth);onNotice('Puzzle created successfully.');setF({title:'',category:'LOGIC',difficulty:'EASY',prompt:'',answer:'',basePoints:100});onDone()}catch(e){onNotice('Admin action failed: '+e.message)}};return <div className="admin-form"><h2><Plus size={19}/> Create puzzle</h2><div className="form-grid">{[['title','Puzzle title'],['prompt','Question / prompt'],['answer','Correct answer']].map(([k,l])=><input key={k} placeholder={l} value={f[k]} onChange={e=>setF({...f,[k]:e.target.value})}/>)}<select value={f.category} onChange={e=>setF({...f,category:e.target.value})}>{['SUDOKU','WORD','NUMBER','MEMORY','LOGIC','PATTERN','BRAIN'].map(x=><option>{x}</option>)}</select><select value={f.difficulty} onChange={e=>setF({...f,difficulty:e.target.value})}>{['EASY','MEDIUM','HARD'].map(x=><option>{x}</option>)}</select><input type="number" value={f.basePoints} onChange={e=>setF({...f,basePoints:+e.target.value})}/></div><button className="primary" onClick={add}>Add puzzle →</button></div>}
export default App;
