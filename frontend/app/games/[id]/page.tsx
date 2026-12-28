import SiteLayout from "@/components/SiteLayout";
import { games } from "@/lib/mock-data";
import Link from "next/link";
export function generateStaticParams() { return games.map(g => ({ id: String(g.id) })); }
export default async function GameDetails({ params }: { params: Promise<{id:string}> }) {
  const {id} = await params;
  const game = games.find(g => String(g.id) === id) || games[0];
  return <SiteLayout><main className="container-page py-12"><Link href="/games" className="text-sm text-muted hover:text-white">← All games</Link><div className="mt-6 grid gap-8 lg:grid-cols-[1.3fr_.7fr]"><div><img src={game.image} alt="" className="aspect-video w-full rounded-2xl border border-border object-cover"/><div className="mt-8"><p className="eyebrow">{game.genre}</p><h1 className="mt-2 text-4xl font-black">{game.title}</h1><p className="mt-2 text-sm text-muted">Created by {game.developer}</p><p className="mt-6 max-w-3xl leading-7 text-white/75">{game.description}</p><h2 className="mt-10 text-xl font-bold">About this game</h2><p className="mt-3 leading-7 text-muted">This is a demo game detail page. Connect the game details endpoint to display the real description, screenshots, trailers, builds, changelog and reviews.</p></div></div><aside className="panel h-fit p-6"><div className="flex justify-between"><span className="text-sm text-muted">Community rating</span><span className="font-bold text-gold">★ {game.rating}</span></div><p className="mt-6 text-2xl font-black">{game.priceLabel || "Free"}</p><button className="btn-primary mt-4 w-full">Add to library</button><button className="btn-secondary mt-3 w-full">♡ Add to favorites</button><div className="mt-6 border-t border-border pt-5 text-sm text-muted">Tags: {game.tags?.join(", ")}</div></aside></div></main></SiteLayout>;
}
