import Link from "next/link";
import type { Competition } from "@/lib/types";

const labels: Record<string, string> = { GAME_JAM: "Game Jam", TOURNAMENT: "Tournament", CHALLENGE: "Challenge" };

export default function CompetitionCard({ item }: { item: Competition }) {
  return (
    <Link href={`/competitions/${item.id}`} className="panel card-hover overflow-hidden">
      <div className="relative aspect-[16/8] bg-surface-2"><img src={item.image} alt="" className="h-full w-full object-cover" /><span className="absolute left-3 top-3 rounded-full bg-[#1a1722]/90 px-3 py-1 text-xs font-bold text-gold">{labels[item.type] || item.type}</span></div>
      <div className="p-5">
        <div className="mb-2 flex items-center justify-between gap-3"><h3 className="font-bold">{item.name}</h3><span className="rounded-full bg-purple/15 px-2.5 py-1 text-[10px] font-bold uppercase tracking-wide text-[#c8b7ff]">{item.status}</span></div>
        <p className="text-sm leading-6 text-muted">{item.description}</p>
        <div className="mt-5 flex flex-wrap items-center justify-between gap-3 border-t border-border pt-4 text-xs text-muted"><span>♟ {item.participants} participants</span><span>{item.startDate} – {item.endDate}</span></div>
      </div>
    </Link>
  );
}
