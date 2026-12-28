import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import CompetitionCard from "@/components/CompetitionCard";
import { competitions } from "@/lib/mock-data";
export default function GameJamsPage() {
  const jams=competitions.filter(c=>c.type==="GAME_JAM");
  return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="MAKE A GAME IN GOOD COMPANY" title="Game Jams" description="Short creative events with a theme, a deadline and a community ready to play what you make." action={<a href="/competitions/create" className="btn-primary">Host a jam</a>}/><div className="mb-8 panel p-6 sm:p-8"><p className="eyebrow">HOW IT WORKS</p><div className="mt-5 grid gap-6 sm:grid-cols-3">{[["01","Find a theme","Choose a jam that sparks an idea."],["02","Make something","Work solo or team up with other creators."],["03","Share & get feedback","Submit your game and discover everyone else's."]].map(x=><div key={x[0]}><p className="text-sm font-black text-gold">{x[0]}</p><h3 className="mt-2 font-bold">{x[1]}</h3><p className="mt-1 text-sm text-muted">{x[2]}</p></div>)}</div></div><div className="grid gap-5 lg:grid-cols-3">{jams.map(c=><CompetitionCard key={c.id} item={c}/>)}</div></main></SiteLayout>;
}
