const API = import.meta.env.VITE_API_URL ?? (window.location.port === '5173' ? 'http://localhost:8080' : '');
export const get = async (path, auth) => {
  const res = await fetch(API + path, {headers: auth ? {Authorization:'Basic '+btoa(auth.username+':'+auth.password)} : {}});
  if (!res.ok) throw new Error(await res.text());
  return res.json();
};
export const post = async (path, body, auth) => {
  const res = await fetch(API + path, {method:'POST',headers:{'Content-Type':'application/json',...(auth?{Authorization:'Basic '+btoa(auth.username+':'+auth.password)}:{})},body:JSON.stringify(body)});
  const data = await res.json().catch(()=>({}));
  if (!res.ok) throw new Error(data.message || 'Request failed');
  return data;
};
export const remove = async (path, auth) => {
  const res=await fetch(API+path,{method:'DELETE',headers:{Authorization:'Basic '+btoa(auth.username+':'+auth.password)}});
  if(!res.ok) throw new Error('Delete failed'); return res.json();
};
