import { ReactNode } from "react";

export interface Food {
  id: number;
  productName: string;
  price: number;
  category: string;
  description: string;
  image: string;
  comments: string[];
  score: number;
  isFavorite: boolean;
}

export interface ButtonProps {
  children?: ReactNode;
  divStyles?: string;
  text: string;
  textColor: string;
  textDarkColor: string;
  bg: string;
  darkBg: string;
  onclick?: (e: React.MouseEvent) => void;
}

export interface FormProps {
  children: ReactNode;
  url: string;
  text: string;
  buttonTitle: string;
  linkTitle: string;
}

export interface FormInputProps {
  children: ReactNode;
  inputType: string;
  placeholder: string;
}
