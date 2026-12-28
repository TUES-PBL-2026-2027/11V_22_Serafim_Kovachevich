export default function EmptyState({ title, description }: { title: string; description: string }) {
  return <div className="panel flex flex-col items-center px-6 py-14 text-center"><div className="mb-4 flex h-14 w-14 items-center justify-center rounded-2xl bg-purple/15 text-2xl text-gold">✦</div><h2 className="text-lg font-bold">{title}</h2><p className="mt-2 max-w-md text-sm leading-6 text-muted">{description}</p></div>;
}
