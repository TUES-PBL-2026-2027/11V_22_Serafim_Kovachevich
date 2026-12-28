export type Game = {
  id: string | number;
  title: string;
  description: string;
  developer: string;
  genre: string;
  image: string;
  rating: number;
  priceLabel?: string;
  tags?: string[];
};

export type Competition = {
  id: string | number;
  name: string;
  description: string;
  type: "GAME_JAM" | "TOURNAMENT" | "CHALLENGE" | string;
  status: "DRAFT" | "OPEN" | "ACTIVE" | "FINISHED" | string;
  startDate: string;
  endDate: string;
  participants: number;
  image: string;
};

export type ApiError = { message?: string; error?: string };
