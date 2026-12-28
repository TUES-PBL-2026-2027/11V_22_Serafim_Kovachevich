import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import CompetitionCard from "@/components/CompetitionCard";
import { competitions } from "@/lib/mock-data";
export default function CompetitionsPage() {
  return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="MAKE SOMETHING. PLAY SOMETHING." title="Competitions" description="Join game jams, tournaments and creative challenges—or organize one of your own." action={<a href="/competitions/create" className="btn-primary">＋ Create competition</a>}/><div className="mb-7 flex flex-wrap gap-2">{["All events","Game Jams","Tournaments","Challenges"].map((x,i)=><span key={x} className={`rounded-full border px-4 py-2 text-xs font-bold ${i===0?"border-purple bg-purple/15 text-white":"border-border text-muted"}`}>{x}</span>)}</div><div className="grid gap-5 lg:grid-cols-3">{competitions.map(item=><CompetitionCard key={item.id} item={item}/>)}</div></main></SiteLayout>;
}
