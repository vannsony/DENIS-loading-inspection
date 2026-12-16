# Adding or correcting a language

Each language is one file in this folder: `<code>.js`, for example `nl.js`.

    LANG_TEXT.nl={
    s1:"Zending",
    ...
    };

* Copy `en.js` to `<code>.js`, change the first line to `LANG_TEXT.<code>={` and translate the text between the quotes.
  Never change the key on the left (`s1`, `h_plant`, …).
* Keep placeholders such as `{n}`, `{f}`, `{v}` exactly as in English.
* A key you leave out simply shows English only, so a partial file still works.
* Register the language in two places:
  * `src/i18n.js` → add `["<code>","Native name"]` to `LANGS` (this is the list on the language screen);
  * `build.py` → add `'<code>'` to `LANG_FILES`.
* Run `python3 build.py` and copy `index.html` to the app (see the main README).

Current languages: fr, es (Latin America), ar, ko, ja, zh, ru, pt (Portugal), nl, ml (Malayalam).
The ru, pt, nl and ml texts were machine-assisted: have a native speaker check them.
The PDF report itself always stays in English.
