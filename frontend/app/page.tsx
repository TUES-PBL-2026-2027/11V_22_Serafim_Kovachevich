import Link from "next/link";
import SiteLayout from "@/components/SiteLayout";
import GameCard from "@/components/GameCard";
import CompetitionCard from "@/components/CompetitionCard";
import { games, competitions } from "@/lib/mock-data";

export default function HomePage() {
  return <SiteLayout>
    <main>
      <section className="relative overflow-hidden border-b border-border">
        <div className="pointer-events-none absolute -right-32 -top-32 h-[520px] w-[520px] rounded-full bg-purple/15 blur-[120px]" />
        <div className="container-page relative grid min-h-[570px] items-center gap-12 py-20 lg:grid-cols-[1.05fr_.95fr]">
          <div><p className="eyebrow mb-5">THE INDIE GAME COMMUNITY</p><h1 className="max-w-2xl text-5xl font-black leading-[1.06] tracking-tight sm:text-6xl">Small games.<br/><span className="text-[#b9a3ff]">Big worlds.</span><br/>Real competition.</h1><p className="mt-6 max-w-xl text-base leading-7 text-muted">Discover games made by independent creators, join game jams, compete in tournaments and find your people.</p><div className="mt-8 flex flex-wrap gap-3"><Link href="/games" className="btn-primary">Explore games <span>→</span></Link><Link href="/competitions" className="btn-secondary">Explore competitions</Link></div><div className="mt-12 flex flex-wrap gap-8 text-sm"><div><strong className="block text-2xl text-white">Indie</strong><span className="text-xs text-muted">First, always</span></div><div><strong className="block text-2xl text-white">Create</strong><span className="text-xs text-muted">Publish your work</span></div><div><strong className="block text-2xl text-white">Compete</strong><span className="text-xs text-muted">Play for something</span></div></div></div>
          <div className="relative mx-auto w-full max-w-[540px]">
            <div className="absolute -inset-5 rounded-[32px] bg-purple/15 blur-2xl"/>
            <div className="relative grid grid-cols-2 gap-3">
              {games.slice(0,4).map((game, i) => <div key={game.id} className={`panel overflow-hidden ${i===1 || i===2 ? "translate-y-7" : ""}`}><img src={game.image} alt="" className="aspect-[4/5] w-full object-cover"/><div className="p-3"><p className="font-bold">{game.title}</p><p className="mt-1 text-xs text-muted">{game.genre}</p></div></div>)}
            </div>
            <div className="absolute -bottom-5 left-1/2 -translate-x-1/2 rounded-xl border border-border bg-[#211d2c] px-5 py-3 text-center shadow-xl"><p className="text-xs text-muted">Your next favorite game is out there.</p><p className="mt-1 text-sm font-bold text-gold">Go find it ✦</p></div>
          </div>
        </div>
      </section>
      <section className="container-page py-16"><div className="mb-7 flex items-end justify-between"><div><p className="eyebrow mb-2">HAND-PICKED WORLDS</p><h2 className="text-2xl font-black sm:text-3xl">Games worth discovering</h2></div><Link href="/games" className="text-sm font-bold text-[#b9a3ff]">Browse all →</Link></div><div className="grid gap-5 sm:grid-cols-2 lg:grid-cols-4">{games.map(game=><GameCard key={game.id} game={game}/>)}</div></section>
      <section className="border-y border-border bg-[#1d1927] py-16"><div className="container-page"><div className="mb-7 flex items-end justify-between"><div><p className="eyebrow mb-2">PLAY TOGETHER</p><h2 className="text-2xl font-black sm:text-3xl">Competitions & game jams</h2></div><Link href="/competitions" className="text-sm font-bold text-[#b9a3ff]">See all →</Link></div><div className="grid gap-5 lg:grid-cols-3">{competitions.map(item=><CompetitionCard key={item.id} item={item}/>)}</div></div></section>
      <section className="container-page py-20"><div className="panel relative overflow-hidden p-8 sm:p-12"><div className="absolute -right-20 -top-24 h-72 w-72 rounded-full bg-gold/10 blur-[80px]"/><div className="relative max-w-2xl"><p className="eyebrow mb-3">MADE FOR CREATORS</p><h2 className="text-3xl font-black sm:text-4xl">Your game deserves a place to shine.</h2><p className="mt-4 leading-7 text-muted">Build your developer profile, publish your projects, find collaborators and take part in creative challenges.</p><Link href="/register" className="btn-primary mt-7">Join the community →</Link></div></div></section>
    </main>
  </SiteLayout>;
}
