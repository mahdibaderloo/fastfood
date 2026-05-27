import { Link } from "react-router-dom";
import { FormProps } from "../../types/types";
import Button from "../../components/Button";

export default function Form({
  children,
  url,
  text,
  buttonTitle,
  linkTitle,
}: FormProps) {
  return (
    <form className="w-[75%] flex flex-col gap-4 justify-center items-center mx-auto">
      {children}
      <p className="text-sm text-neutral-800/40 dark:text-amber-200/40">
        {text}{" "}
        <Link
          to={url}
          className="text-neutral-800/70 dark:text-amber-200/70 underline lg:cursor-pointer"
        >
          {linkTitle}
        </Link>
      </p>
      <Button
        text={buttonTitle}
        bg="bg-neutral-800"
        darkBg="bg-amber-300"
        textColor="text-amber-300"
        textDarkColor="text-neutral-800"
      />
    </form>
  );
}
