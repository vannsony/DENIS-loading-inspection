/* Container line drawings, modelled on Appendix C.
   Each view = {w,h,p:[prims]} in drawing units. Same data feeds the on-screen SVG and the PDF.
   prim: ["r",x,y,w,h,lw,fill,dash] ["l",x1,y1,x2,y2,lw,dash] ["c",cx,cy,r,lw,fill] */
const VIEWS=(function(){
  const R=(x,y,w,h,lw,f,d)=>["r",x,y,w,h,lw||0,!!f,d||null], L=(a,b,c,e,lw,d)=>["l",a,b,c,e,lw||.25,d||null], C=(x,y,r,lw,f)=>["c",x,y,r,lw||0,!!f];
  const W=100,H=24,P=2.2;
  function side(o){ // o: hinges 'L'|'R', plate 'L'|'R'|null, kind 'side'|'top'|'bottom'
    const p=[R(0,0,W,H,.75),L(0,1.4,W,1.4,.35),L(0,H-1.4,W,H-1.4,.35),R(0,0,P,H,.35),R(W-P,0,P,H,.35),
      R(0,0,P,1.6,0,1),R(W-P,0,P,1.6,0,1),R(0,H-1.6,P,1.6,0,1),R(W-P,H-1.6,P,1.6,0,1)];
    if(o.kind==="bottom"){ // cross-members + gooseneck tunnel at reefer end
      const tx=26;p.push(R(P,6.6,tx-P,10.8,.35),L(P,15.6,tx,15.6,.2));
      for(let k=1;k<=21;k++){const x=P+k*(W-2*P)/22;if(x<tx){p.push(L(x,1.4,x,6.6,.25),L(x,17.4,x,H-1.4,.25));}else p.push(L(x,1.4,x,H-1.4,.25));}
    }else{
      for(let k=1;k<=9;k++){const x=P+k*(W-2*P)/10;p.push(L(x,1.4,x,H-1.4,.18,[.5,.55]));}
      if(o.hinges){const hx=o.hinges==="R"?W-P-.9:P;[4,9.5,15,19.5].forEach(y=>p.push(R(hx,y,.9,1.1,0,1)));}
      if(o.plate){const px=o.plate==="L"?P+1:W-P-3.2;p.push(R(px,17.2,2.2,3.8,.25));}
    }
    return{w:W,h:H,p};
  }
  const front=(()=>{const w=34,h=40,p=[R(0,0,w,h,.75),R(0,0,w,2,0,1),R(0,h-2,w,2,0,1),R(0,0,1.6,h,0,1),R(w-1.6,0,1.6,h,0,1),
      R(2.6,3,13.9,34,.35),R(17.5,3,13.9,34,.35),R(3.6,4,11.9,32,.15),R(18.5,4,11.9,32,.15)];
    [5.3,13.8,20.2,28.7].forEach(x=>{p.push(L(x,2,x,h-2,.5),C(x,2.7,.6,0,1),C(x,h-2.7,.6,0,1),R(x-.5,18,1,4.6,0,1));});
    return{w,h,p};})();
  const back=(()=>{const w=34,h=40,p=[R(0,0,w,h,.75),R(0,0,1.6,h,0,1),R(w-1.6,0,1.6,h,0,1),R(0,0,w,1.6,0,1),R(0,h-1.6,w,1.6,0,1),
      R(3.2,3.2,13,11.5,.35),C(9.7,8.3,2.7,.3),L(7.4,8.3,12,8.3,.3),L(9,13.2,10.4,13.2,.3),
      R(17.8,3.2,13,11.5,.35),L(23.6,13.2,25,13.2,.3),
      C(10.5,25,7,.32),C(10.5,25,5,.25),C(10.5,25,3,.25),C(10.5,25,.8,0,1),L(3.5,25,17.5,25,.18),L(10.5,18,10.5,32,.18),
      R(20,18.5,9,13,.3),R(21.6,20.2,5.8,3.6,.3),R(21.9,26.3,1.2,1,0,1),R(23.9,26.3,1.2,1,0,1),R(25.9,26.3,1.2,1,0,1)];
    [34.2,35.4,36.6].forEach(y=>p.push(L(3.5,y,30.5,y,.2)));return{w,h,p};})();
  const interior=(()=>{const DW=17,G=1.5,ox=DW+G,w0=46,h=50,w=w0+2*(DW+G),ix=ox+16.5,iy=17,iw=13,ih=15,p=[R(ox,0,w0,h,.75),R(ix,iy,iw,ih,.45),
      L(ox,0,ix,iy,.4),L(ox+w0,0,ix+iw,iy,.4),L(ox,h,ix,iy+ih,.4),L(ox+w0,h,ix+iw,iy+ih,.4)];
    [.33,.66].forEach(t=>{const x=ox+t*16.5,y=t*iy,x2=ox+w0-t*(w0-16.5-iw),y2=h-t*(h-iy-ih),d=[.55,.55];p.push(L(x,y,x2,y,.18,d),L(x,y,x,y2,.18,d),L(x2,y,x2,y2,.18,d));});
    for(let k=0;k<5;k++)p.push(L(ix+2,iy+2+k*.9,ix+iw-2,iy+2+k*.9,.2));
    for(let k=0;k<=12;k++)p.push(L(ix+k*iw/12,iy+ih,ox+k*w0/12,h,.2));
    /* the two doors swung open against the sides, seen from inside: inner face only (gasket, panel, hinges on the frame side) — the locking bars are outside, so not drawn */
    [[0,ox-.2],[ox+w0+G,ox+w0+.2]].forEach(([x,hx])=>{p.push(R(x,1.5,DW,h-3,.5),R(x+1.2,2.7,DW-2.4,h-5.4,.25,0,[.6,.5]));
      for(let k=1;k<=5;k++)p.push(L(x+2.4,2.7+k*(h-5.4)/6,x+DW-2.4,2.7+k*(h-5.4)/6,.15));
      [7,24,41].forEach(hy=>p.push(R(Math.min(hx,x+DW)-(hx<x?0:.9),hy,.9,2,0,1)));});
    p.unshift(R(-.6,-.6,w+1.2,h+1.2,.75));
    return{w,h,p};})();
  return{
    L:side({kind:"side",hinges:"R",plate:"L"}), R:side({kind:"side",hinges:"L",plate:"R"}),
    T:side({kind:"top"}), B:side({kind:"bottom"}), F:front, K:back, I:interior,
    /* which end symbol goes left/right under each side view (s = snowflake/reefer, d = doors) */
    ends:{L:["s","d"],R:["d","s"],T:["s","d"],B:["s","d"],F:["d",""],K:["s",""],I:["",""]}
  };
})();
function viewSVG(id){const v=VIEWS[id];let s=`<svg viewBox="-.4 -.4 ${v.w+.8} ${v.h+.8}" preserveAspectRatio="none" aria-hidden="true">`;
  v.p.forEach(q=>{const dash=q[0]==="l"?q[6]:q[7];const da=dash?` stroke-dasharray="${dash.join(" ")}"`:"";
    if(q[0]==="r")s+=`<rect x="${q[1]}" y="${q[2]}" width="${q[3]}" height="${q[4]}" ${q[6]?'class="fl"':`class="st" stroke-width="${q[5]}"${da}`}/>`;
    else if(q[0]==="l")s+=`<line x1="${q[1]}" y1="${q[2]}" x2="${q[3]}" y2="${q[4]}" class="st" stroke-width="${q[5]}"${da}/>`;
    else s+=`<circle cx="${q[1]}" cy="${q[2]}" r="${q[3]}" ${q[5]?'class="fl"':`class="st" stroke-width="${q[4]}"`}/>`;});
  return s+"</svg>";}
const SYM={s:`<svg viewBox="-5 -5 10 10" class="sym"><g class="st" stroke-width="1.1"><line x1="0" y1="-4.2" x2="0" y2="4.2"/><line x1="-3.6" y1="-2.1" x2="3.6" y2="2.1"/><line x1="-3.6" y1="2.1" x2="3.6" y2="-2.1"/></g></svg>`,
  d:`<svg viewBox="0 0 10 10" class="sym"><g class="st" stroke-width=".9"><rect x="1" y="1" width="8" height="8"/><line x1="3.7" y1="1" x2="3.7" y2="9"/><line x1="6.3" y1="1" x2="6.3" y2="9"/><line x1="5" y1="1" x2="5" y2="9"/></g></svg>`};
