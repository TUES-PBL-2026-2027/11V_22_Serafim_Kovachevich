 "use client";
import { useMemo, useState } from "react";
import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import GameCard from "@/components/GameCard";
import { games } from "@/lib/mock-data";

export default function GamesPage() {
  const [query, setQuery] = useState("");
  const [genre, setGenre] = useState("All");
  const filtered = useMemo(() => games.filter(g => (genre === "All" || g.genre === genre) && `${g.title} ${g.developer} ${g.description}`.toLowerCase().includes(query.toLowerCase())), [query, genre]);
  return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="EXPLORE THE ARCADE" title="Discover games" description="Find your next favorite from independent creators around the world." action={<a href="/games/publish" className="btn-primary">＋ Publish a game</a>}/><div className="mb-7 flex flex-col gap-3 sm:flex-row"><input className="field max-w-md" placeholder="Search games or developers..." value={query} onChange={e=>setQuery(e.target.value)}/><select className="field sm:max-w-48" value={genre} onChange={e=>setGenre(e.target.value)}><option>All</option>{[...new Set(games.map(g=>g.genre))].map(g=><option key={g}>{g}</option>)}</select></div><p className="mb-4 text-xs text-muted">{filtered.length} games found · Demo content until connected to your games API</p><div className="grid gap-5 sm:grid-cols-2 lg:grid-cols-4">{filtered.map(game=><GameCard key={game.id} game={game}/>)}</div></main></SiteLayout>;
}
