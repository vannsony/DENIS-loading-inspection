/* Photo pictograms: what is expected inside the frame. viewBox 0 0 160 120.
   Classes: s = drawing line, a = accent (the subject), t = text, f = filled accent. Viewfinder corners are added around every scene. */
const PX=(function(){
  const VF='<path class="vf" d="M5 19V5H19M141 5H155V19M155 101V115H141M19 115H5V101"/>';
  const box='<rect class="s" x="30" y="12" width="100" height="94" rx="4"/>';
  const ctrl=(label,val,y0)=>`<rect class="s" x="34" y="${y0}" width="92" height="${58}" rx="4"/><rect class="a" x="44" y="${y0+9}" width="72" height="28" rx="2"/>
    <text class="t" x="50" y="${y0+20}" font-size="8">${label}</text><text class="t b" x="112" y="${y0+32}" font-size="16" text-anchor="end">${val}</text>
    <circle class="s" cx="54" cy="${y0+47}" r="3.5"/><circle class="s" cx="70" cy="${y0+47}" r="3.5"/><circle class="s" cx="86" cy="${y0+47}" r="3.5"/><rect class="s" x="98" y="${y0+43}" width="18" height="8" rx="2"/>`;
  const cartons=(x,y,c,r,w,h)=>{let s="";for(let i=0;i<r;i++)for(let j=0;j<c;j++)s+=`<rect class="s" x="${x+j*w}" y="${y+i*h}" width="${w}" height="${h}"/>`;return s;};
  return{
    cont:`<rect class="s" x="22" y="10" width="116" height="102"/><line class="s" x1="80" y1="10" x2="80" y2="112"/>
      <line class="s w" x1="34" y1="10" x2="34" y2="112"/><line class="s w" x1="68" y1="10" x2="68" y2="112"/><line class="s w" x1="92" y1="52" x2="92" y2="112"/><line class="s w" x1="126" y1="52" x2="126" y2="112"/>
      <rect class="a" x="86" y="16" width="48" height="28" rx="2"/><text class="t b" x="110" y="28" font-size="8.5" text-anchor="middle">ABCU</text><text class="t b" x="110" y="39" font-size="8.5" text-anchor="middle">1234567</text>
      <rect class="s" x="64" y="70" width="8" height="12"/><rect class="s" x="88" y="70" width="8" height="12"/>`,
    seal:`<line class="s w" x1="58" y1="6" x2="58" y2="114"/><line class="s w" x1="102" y1="6" x2="102" y2="114"/>
      <rect class="s" x="52" y="46" width="12" height="22" rx="2"/><line class="s w" x1="64" y1="57" x2="96" y2="57"/>
      <circle class="a f" cx="76" cy="44" r="6"/><rect class="a" x="73" y="48" width="6" height="26"/><rect class="a" x="70" y="74" width="12" height="6" rx="1"/>
      <path class="a" d="M79 62 L110 70"/><rect class="a" x="104" y="62" width="50" height="18" rx="3"/><text class="t b" x="129" y="74" font-size="8" text-anchor="middle">H1234567</text>`,
    interior:`<rect class="s" x="14" y="10" width="132" height="100"/><rect class="a" x="60" y="40" width="40" height="32"/>
      <line class="s" x1="14" y1="10" x2="60" y2="40"/><line class="s" x1="146" y1="10" x2="100" y2="40"/><line class="s" x1="14" y1="110" x2="60" y2="72"/><line class="s" x1="146" y1="110" x2="100" y2="72"/>
      <line class="s" x1="66" y1="46" x2="94" y2="46"/><line class="s" x1="66" y1="50" x2="94" y2="50"/><line class="s" x1="66" y1="54" x2="94" y2="54"/>
      ${[0,1,2,3,4,5,6,7,8].map(k=>`<line class="s thin" x1="${60+k*5}" y1="72" x2="${14+k*16.5}" y2="110"/>`).join("")}`,
    tset:ctrl("SP","-20.0",22),
    tinit:ctrl("AIR","-2.0",22),
    tclose:`${ctrl("RET","-6.4",6)}<rect class="s" x="40" y="78" width="80" height="34"/><line class="s" x1="80" y1="78" x2="80" y2="112"/><line class="s w" x1="72" y1="84" x2="72" y2="106"/><line class="s w" x1="88" y1="84" x2="88" y2="106"/>`,
    trel:`${ctrl("RET","-15.8",6)}<rect class="s" x="22" y="78" width="84" height="26"/><rect class="s" x="108" y="86" width="22" height="18" rx="2"/><line class="s" x1="114" y1="86" x2="114" y2="95"/>
      <circle class="s" cx="36" cy="108" r="5"/><circle class="s" cx="54" cy="108" r="5"/><circle class="s" cx="120" cy="108" r="5"/><path class="a" d="M134 96 H150 M144 90 L150 96 L144 102"/>`,
    thermo:`${cartons(16,58,4,2,28,26)}<rect class="a f2" x="64" y="40" width="30" height="18" rx="3"/><rect class="a" x="69" y="44" width="14" height="8"/>
      <line class="s" x1="134" y1="10" x2="134" y2="112"/><line class="s w" x1="142" y1="10" x2="142" y2="112"/>
      <path class="a" d="M100 30 L106 24 M100 30 L94 24" /><line class="a" x1="100" y1="16" x2="100" y2="30"/>`,
    trsn:`<rect class="s" x="22" y="16" width="116" height="88" rx="8"/><rect class="a" x="36" y="28" width="88" height="62" rx="3"/>
      ${[0,3,5,9,11,14,17,19,23,26,28,31,35,37,40,43,46,48].map(x=>`<line class="s" x1="${46+x}" y1="40" x2="${46+x}" y2="62" stroke-width="${x%3?1.2:2.4}"/>`).join("")}
      <text class="t b" x="80" y="78" font-size="10" text-anchor="middle">S/N 88214</text>`,
    core:`<path class="s" d="M20 54 L44 38 L136 38 L112 54 Z M112 54 L136 38 L136 92 L112 108 Z"/><rect class="s" x="20" y="54" width="92" height="54"/>
      <line class="s thin" x1="20" y1="81" x2="112" y2="81"/><circle class="a f" cx="66" cy="82" r="3"/>
      <rect class="a" x="74" y="6" width="50" height="24" rx="4"/><text class="t b" x="99" y="23" font-size="11" text-anchor="middle">-19.2</text>
      <line class="a w" x1="88" y1="30" x2="66" y2="82"/><rect class="a" x="80" y="88" width="28" height="16"/><line class="s thin" x1="84" y1="93" x2="104" y2="93"/><line class="s thin" x1="84" y1="98" x2="98" y2="98"/><text class="t b" x="122" y="118" font-size="8" text-anchor="middle">LOT</text>`,
    ncr:`${cartons(12,30,2,2,34,30)}<path class="s" d="M24 40 L32 50 L28 56 L36 64"/>
      <circle class="a" cx="92" cy="56" r="30"/><path class="a" d="M80 46 L90 56 L84 62 L98 72"/><line class="a w" x1="114" y1="78" x2="140" y2="104"/>
      <rect class="s" x="12" y="98" width="70" height="10"/>${[0,1,2,3,4,5,6,7,8,9,10,11,12,13,14].map(k=>`<line class="s thin" x1="${14+k*4.6}" y1="98" x2="${14+k*4.6}" y2="${k%5?102:105}"/>`).join("")}`,
    defect:`<rect class="s" x="12" y="20" width="136" height="76"/>${[0,1,2,3,4,5,6,7,8,9,10].map(k=>`<line class="s thin" x1="${24+k*11.5}" y1="20" x2="${24+k*11.5}" y2="96"/>`).join("")}
      <ellipse class="a f2" cx="92" cy="60" rx="18" ry="11"/><circle class="mk" cx="118" cy="40" r="8"/><text class="t mkt" x="118" y="43.5" font-size="10" text-anchor="middle">2</text>`,
    other:`${cartons(20,52,3,2,34,28)}<rect class="a" x="98" y="16" width="44" height="30" rx="2"/><line class="a" x1="104" y1="26" x2="134" y2="26"/><line class="a" x1="104" y1="34" x2="126" y2="34"/>
      <line class="a" x1="98" y1="46" x2="88" y2="56"/>`,
    ispm:`<rect class="s" x="12" y="14" width="136" height="9"/><rect class="s" x="16" y="23" width="24" height="20"/><rect class="s" x="68" y="23" width="24" height="20"/><rect class="s" x="120" y="23" width="24" height="20"/><rect class="s" x="12" y="43" width="136" height="7"/>
      <rect class="a" x="70" y="27" width="20" height="12"/><path class="a" d="M80 39 L56 62 M90 39 L132 62"/>
      <rect class="a" x="40" y="62" width="92" height="46" rx="3"/><line class="a" x1="68" y1="62" x2="68" y2="108"/>
      <path class="a f2" d="M54 72 C47 80 47 92 54 100 C61 92 61 80 54 72 Z"/><line class="a" x1="54" y1="74" x2="54" y2="100"/>
      <text class="t b" x="100" y="78" font-size="9" text-anchor="middle">IPPC</text><text class="t b" x="100" y="91" font-size="8" text-anchor="middle">XX-000</text><text class="t b" x="100" y="103" font-size="8" text-anchor="middle">HT</text>`,
    _vf:VF
  };
})();
const pxKey=k=>/^(core|rc)/.test(k)?"core":/^ncr/.test(k)?"ncr":k;
function pxSVG(k){const s=PX[pxKey(k)];return s?`<svg class="px" viewBox="0 0 160 120" aria-hidden="true">${PX._vf}${s}</svg>`:"";}
