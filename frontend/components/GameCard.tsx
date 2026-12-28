import Link from "next/link";
import type { Game } from "@/lib/types";

export default function GameCard({ game }: { game: Game }) {
  return (
    <Link href={`/games/${game.id}`} className="panel card-hover group overflow-hidden">
      <div className="relative aspect-[16/10] overflow-hidden bg-surface-2">
        <img src={game.image} alt="" className="h-full w-full object-cover transition duration-500 group-hover:scale-105" />
        <span className="absolute left-3 top-3 rounded-full bg-black/65 px-3 py-1 text-xs font-bold text-white backdrop-blur">{game.genre}</span>
      </div>
      <div className="p-4">
        <div className="flex items-start justify-between gap-3"><h3 className="font-bold text-white group-hover:text-blush">{game.title}</h3><span className="text-xs text-gold">★ {game.rating.toFixed(1)}</span></div>
        <p className="mt-1 text-xs text-muted">by {game.developer}</p>
        <p className="mt-3 line-clamp-2 text-sm leading-5 text-white/70">{game.description}</p>
        <div className="mt-4 flex items-center justify-between"><span className="text-xs text-muted">{game.tags?.join(" · ")}</span><span className="text-xs font-bold text-gold">{game.priceLabel || "Explore"}</span></div>
      </div>
    </Link>
  );
}
