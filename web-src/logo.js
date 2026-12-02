/* DENIS logo: "ĐENIS" (crossed D) + "MAISON FONDÉE EN 1862" spaced to the same width. Drawn on canvas at any size and colour. */
const LOGO=(function(){const cache={};
  async function make(color,capPx){const key=color+capPx;if(cache[key])return cache[key];
    try{await document.fonts.load(`500 ${capPx*1.43}px "Montserrat"`);await document.fonts.load(`500 ${capPx*.4}px "Montserrat"`);}catch(e){}
    const H=capPx,F=H/0.70,c=document.createElement("canvas"),g=c.getContext("2d");
    const fBig=`500 ${F}px "Montserrat","Helvetica Neue",Arial,sans-serif`,fTag=`500 ${H*.37}px "Montserrat","Helvetica Neue",Arial,sans-serif`;
    g.font=fBig;const L=[..."DENIS"].map(ch=>{const m=g.measureText(ch);return{ch,l:m.actualBoundingBoxLeft,w:m.actualBoundingBoxLeft+m.actualBoundingBoxRight};});
    const gap=H*1.02,barL=H*.22,W=L.reduce((a,x)=>a+x.w,0)+gap*(L.length-1);
    const tag="MAISON FONDÉE EN 1862";g.font=fTag;const tw=[...tag].map(ch=>g.measureText(ch).width),sp=(W-tw.reduce((a,b)=>a+b,0))/(tag.length-1);
    const padL=barL+H*.05,pad=H*.12,base=pad+H,tBase=base+H*.66;
    c.width=Math.ceil(padL+W+pad);c.height=Math.ceil(tBase+H*.14);g.fillStyle=color;
    g.font=fBig;let x=padL;L.forEach(o=>{g.fillText(o.ch,x+o.l,base);x+=o.w+gap;});
    const t=H*.125;g.fillRect(padL-barL,base-H/2-t/2,barL+H*.34,t);              /* the bar of the Đ */
    g.font=fTag;x=padL;[...tag].forEach((ch,i)=>{g.fillText(ch,x,tBase);x+=tw[i]+sp;});
    return cache[key]={src:c.toDataURL("image/png"),w:c.width,h:c.height};}
  return{make};})();
