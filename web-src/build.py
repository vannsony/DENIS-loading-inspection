# Rebuilds app/src/main/assets/index.html from the editable sources in this folder.
# Needs next to this script: jspdf.umd.min.js (jsPDF 2.5.1: npm i jspdf@2.5.1, node_modules/jspdf/dist/jspdf.umd.min.js)
# and zxing.umd.min.js (@zxing/library 0.21.3, Apache-2.0: npm i @zxing/library@0.21.3, node_modules/@zxing/library/umd/index.min.js).
# Texts: one file per language in lang/ (see lang/README.md); LANG_FILES below lists them.
import os, base64
LANG_FILES=['en','fr','es','ar','ko','ja','zh','ru','pt','nl','ml']
h=os.path.dirname(os.path.abspath(__file__))
r=lambda n:open(os.path.join(h,n),encoding='utf-8').read()
b=lambda n:base64.b64encode(open(os.path.join(h,n),'rb').read()).decode()
lora=('@font-face{font-family:"Lora";font-style:normal;font-weight:400;src:url(data:font/woff2;base64,%s) format("woff2")}\n'
      '@font-face{font-family:"Lora";font-style:italic;font-weight:400;src:url(data:font/woff2;base64,%s) format("woff2")}')%(b('lora-latin-400-normal.woff2'),b('lora-latin-400-italic.woff2'))
mont=('@font-face{font-family:"Montserrat";font-weight:400;src:url(data:font/woff2;base64,%s) format("woff2")}\n@font-face{font-family:"Montserrat";font-weight:500;src:url(data:font/woff2;base64,%s) format("woff2")}')%(b('montserrat-latin-400-normal.woff2'),b('montserrat-latin-500-normal.woff2'))
s=r('app.html').replace('/*LORA*/',lora).replace('/*MONT*/',mont).replace('/*JSPDF*/',r('jspdf.umd.min.js').replace('</script','<\\/script')+'\n'+r('zxing.umd.min.js').replace('</script','<\\/script')).replace('/*I18N*/','const LANG_TEXT={};\n'+''.join(r(f'lang/{c}.js') for c in LANG_FILES)+r('i18n.js')).replace('/*VIEWS*/',r('views.js')).replace('/*PICTOS*/',r('pictos.js')).replace('/*LOGO*/',r('logo.js')).replace('/*TRPDF*/',b('appendix_e.pdf')).replace('/*SIPDF*/',b('shipping_instructions.pdf'))
import struct
_w,_h=struct.unpack('>II',open(os.path.join(h,'logo_blue.png'),'rb').read()[16:24])
s=s.replace('/*LOGOPNG*/','const LOGO_PNG={blue:"data:image/png;base64,%s",white:"data:image/png;base64,%s",ar:%.5f};'%(b('logo_blue.png'),b('logo_white.png'),_w/_h))
import datetime as _dt
s=s.replace('__BUILD_DATE__',_dt.date.today().isoformat())  # shown in the 'old copy' warning
open(os.path.join(h,'..','app','src','main','assets','index.html'),'w',encoding='utf-8').write(s)
print('assets/index.html updated')
