# Backend API contract (not implemented yet)

The web/desktop/mobile clients call `${API_BASE_URL}/v1/...` (see `VideoPlatformApi.kt`). **No backend ships with this
repository and none is deployed.** Until `API_BASE_URL` is set, the client performs no content requests and the UI shows
"No videos have been uploaded yet". Responses reuse the existing UI models in `composeApp/.../domain/model` (JSON field
names unchanged so the original screens render without redesign); unknown fields are ignored.

| Client call | Request | Response model |
|---|---|---|
| Home feed / Shorts | `GET /v1/videos?region=XX` | `videos.Youtube` (`items[]`) |
| Recommended / latest | `GET /v1/videos/recommended`, `/v1/videos/latest` | `videos.Youtube` |
| Video page / batch | `GET /v1/videos?ids=a,b` | `videos.Youtube` |
| Search | `GET /v1/search?q=&region=` | `search.Search` |
| Channel | `GET /v1/channels/{id}`, `/branding` | `channel.Channel` |
| Channel videos / sections / community / live / search | `GET /v1/channels/{id}/videos|sections|community|live|search?q=` | `Search` / `Youtube` |
| Playlists | `GET /v1/channels/{id}/playlists`, `GET /v1/playlists/{id}/videos` | `videos.Youtube` |
| Comments | `GET /v1/videos/{id}/comments?order=` | `comments.Comments` |
| Categories | `GET /v1/categories` | `categories.VideoCategories` |

**Playback:** each video item carries `playbackUrl` (direct MP4/HLS URL on your external storage/CDN). The CDN must allow
CORS for your site origin (needed for in-browser playback/download).

**Still to build (server side):** registration/login (e.g. OAuth/JWT), profiles & channel management, resumable uploads
(pre-signed URLs to external storage) + transcoding/thumbnail generation, likes/dislikes, subscriptions, comments writes,
playlist management, view counting, and the metadata database.
