import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "IndieHeaven — Discover. Create. Compete.",
  description: "Discover indie games, join game jams, compete in tournaments and connect with developers.",
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
