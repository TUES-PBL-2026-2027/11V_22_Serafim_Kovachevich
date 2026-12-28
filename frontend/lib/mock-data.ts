import type { Competition, Game } from "./types";

export const games: Game[] = [
  { id: "emberfall", title: "Emberfall", description: "Explore a forgotten kingdom where every flame tells a story.", developer: "Mosslight Studio", genre: "Adventure", image: "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=900&q=85", rating: 4.8, priceLabel: "Free", tags: ["Adventure", "Pixel Art"] },
  { id: "tiny-kingdoms", title: "Tiny Kingdoms", description: "Build a tiny world, meet strange neighbors and shape its future.", developer: "Little Lantern", genre: "Strategy", image: "https://images.unsplash.com/photo-1614294149010-950b698f72c0?w=900&q=85", rating: 4.6, priceLabel: "Free", tags: ["Strategy", "Cozy"] },
  { id: "neon-drift", title: "Neon Drift", description: "A fast arcade racer through a city that never sleeps.", developer: "Afterglow", genre: "Racing", image: "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=900&q=85", rating: 4.9, priceLabel: "Free", tags: ["Arcade", "Racing"] },
  { id: "below-the-root", title: "Below the Root", description: "Descend into a mysterious world beneath the forest.", developer: "Fern & Fable", genre: "RPG", image: "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=900&q=85", rating: 4.7, priceLabel: "Free", tags: ["RPG", "Exploration"] },
];

export const competitions: Competition[] = [
  { id: "moonjam", name: "Moonlight Mini Jam", description: "Make a small game inspired by the theme: After Dark.", type: "GAME_JAM", status: "OPEN", startDate: "2027-01-10", endDate: "2027-01-17", participants: 128, image: "https://images.unsplash.com/photo-1475274047050-1d0c0975c63e?w=900&q=85" },
  { id: "pixel-cup", name: "Indie Pixel Cup", description: "A head-to-head showcase for pixel-art games.", type: "TOURNAMENT", status: "OPEN", startDate: "2027-01-15", endDate: "2027-02-01", participants: 64, image: "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=900&q=85" },
  { id: "speedrun", name: "One More Run", description: "Build or play a challenge around speed and precision.", type: "CHALLENGE", status: "ACTIVE", startDate: "2026-12-20", endDate: "2027-01-05", participants: 42, image: "https://images.unsplash.com/photo-1493711662062-fa541adb3fc8?w=900&q=85" },
];

export const developers = [
  { name: "Mosslight Studio", handle: "@mosslight", bio: "Small team making atmospheric worlds.", games: 3, followers: 1240 },
  { name: "Little Lantern", handle: "@littlelantern", bio: "Cozy games with a little bit of magic.", games: 2, followers: 860 },
  { name: "Afterglow", handle: "@afterglowgames", bio: "Arcade energy, experimental ideas.", games: 4, followers: 2100 },
];
