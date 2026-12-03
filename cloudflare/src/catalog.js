// Replace with your own videos (R2 keys or any direct URL you host).
// Sample entries use Blender Foundation open movies (CC-BY) as placeholders.
export const CHANNEL = { id: "own-channel", title: "My Channel", description: "Self-hosted video platform" };
const T = "https://storage.googleapis.com/gtv-videos-bucket/sample/images/";
export const VIDEOS = [
  { id: "big-buck-bunny", title: "Big Buck Bunny", description: "Blender Foundation open movie (CC-BY).",
    publishedAt: "2024-01-01T00:00:00Z", duration: "PT9M56S", views: 0, likes: 0,
    thumbnail: T + "BigBuckBunny.jpg", url: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4" },
  { id: "sintel", title: "Sintel", description: "Blender Foundation open movie (CC-BY).",
    publishedAt: "2024-01-02T00:00:00Z", duration: "PT14M48S", views: 0, likes: 0,
    thumbnail: T + "Sintel.jpg", url: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4" },
];
