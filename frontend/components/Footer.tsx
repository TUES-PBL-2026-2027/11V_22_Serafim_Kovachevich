import Link from "next/link";

export default function Footer() {
  return (
    <footer className="mt-20 border-t border-border bg-[#14121b]">
      <div className="container-page grid gap-10 py-12 sm:grid-cols-2 lg:grid-cols-4">
        <div className="sm:col-span-2">
          <Link href="/" className="text-2xl font-black"><span className="text-blush">Indie</span><span className="text-gold">Heaven</span><span className="text-purple"> ✦</span></Link>
          <p className="mt-3 max-w-sm text-sm leading-6 text-muted">A home for independent games, creative developers and competitions worth playing for.</p>
        </div>
        <div><h3 className="mb-3 font-bold">Explore</h3><div className="flex flex-col gap-2 text-sm text-muted"><Link href="/games">Games</Link><Link href="/competitions">Competitions</Link><Link href="/game-jams">Game Jams</Link></div></div>
        <div><h3 className="mb-3 font-bold">Community</h3><div className="flex flex-col gap-2 text-sm text-muted"><Link href="/community">Discussions</Link><Link href="/teams">Teams</Link><Link href="/dashboard">Dashboard</Link></div></div>
      </div>
      <div className="border-t border-border py-5 text-center text-xs text-muted">© {new Date().getFullYear()} IndieHeaven. Made for indie creators and players.</div>
    </footer>
  );
}
