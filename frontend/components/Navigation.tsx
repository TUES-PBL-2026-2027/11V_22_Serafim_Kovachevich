"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import { useState } from "react";

const links = [
  { label: "Discover", href: "/games" },
  { label: "Competitions", href: "/competitions" },
  { label: "Game Jams", href: "/game-jams" },
  { label: "Community", href: "/community" },
];

export default function Navigation() {
  const pathname = usePathname();
  const [open, setOpen] = useState(false);
  const isAuth = pathname === "/login" || pathname === "/register";

  return (
    <header className="sticky top-0 z-50 border-b border-white/10 bg-[#17151f]/90 backdrop-blur-xl">
      <nav className="container-page flex h-[72px] items-center justify-between gap-5">
        <Link href="/" className="shrink-0 text-[23px] font-black tracking-tight">
          <span className="text-blush">Indie</span><span className="text-gold">Heaven</span><span className="ml-1 text-purple">✦</span>
        </Link>

        {!isAuth && (
          <div className="hidden items-center gap-7 md:flex">
            {links.map((link) => {
              const active = pathname === link.href || pathname.startsWith(`${link.href}/`);
              return <Link key={link.href} href={link.href} className={`text-sm font-semibold transition ${active ? "text-white" : "text-muted hover:text-white"}`}>{link.label}</Link>;
            })}
          </div>
        )}

        <div className="hidden items-center gap-3 sm:flex">
          <Link href="/login" className="px-3 py-2 text-sm font-semibold text-white/75 hover:text-white">Log in</Link>
          {pathname !== "/register" && <Link href="/register" className="btn-primary !px-4 !py-2 text-sm">Join IndieHeaven</Link>}
        </div>

        <button onClick={() => setOpen(!open)} aria-label="Toggle navigation" className="rounded-lg border border-border px-3 py-2 text-white sm:hidden">
          {open ? "✕" : "☰"}
        </button>
      </nav>
      {open && (
        <div className="border-t border-border bg-[#211d2c] px-5 py-4 sm:hidden">
          <div className="container-page flex flex-col gap-4">
            {links.map((link) => <Link onClick={() => setOpen(false)} key={link.href} href={link.href} className="text-sm font-semibold text-white/80">{link.label}</Link>)}
            <div className="flex gap-3 border-t border-border pt-4">
              <Link href="/login" className="btn-secondary flex-1">Log in</Link>
              <Link href="/register" className="btn-primary flex-1">Sign up</Link>
            </div>
          </div>
        </div>
      )}
    </header>
  );
}
