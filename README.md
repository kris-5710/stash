# Stash 📌

A personal Pinterest-style board for saving anything: images, videos, files and links from Instagram, X, YouTube, TikTok and more.

## Features

- Masonry grid that works on phone and laptop, with light and dark mode
- Upload images, videos and files (button or drag and drop)
- Automatic frame extraction for uploaded videos, with hover scrubbing and a clickable film strip
- Save links with a caption and thumbnail snapshot, so cards survive if the original is deleted
- Search and filter by type
- Everything is stored locally in the browser (IndexedDB), with no account needed

## Run locally

No build step. Open `index.html` in a browser, or serve the folder:

```bash
python3 -m http.server 8000
# then visit http://localhost:8000
```

## Deploy

Pushing to `main` deploys to GitHub Pages through `.github/workflows/pages.yml`.
Enable it once under **Settings → Pages → Source: GitHub Actions**.

## Roadmap

See [docs/ROADMAP.md](docs/ROADMAP.md).

## License

MIT
