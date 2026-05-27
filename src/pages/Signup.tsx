import Header from "../components/Header";
import Form from "../features/login-signup/Form";
import { BiUser } from "react-icons/bi";
import { CgLock } from "react-icons/cg";
import FormInput from "../features/login-signup/FormInput";
import { MdOutlineEmail } from "react-icons/md";

export default function Signup() {
  return (
    <>
      <Header showBackButton={true} pContent="Signup" />
      <main className="min-h-screen overflow-y-scroll lg:overflow-hidden pt-40 sm:pt-24 lg:pt-18">
        <Form
          url="/login"
          text="You have an account?"
          buttonTitle="Signup"
          linkTitle="Login"
        >
          <FormInput inputType="text" placeholder="Username">
            <BiUser className="text-xl text-neutral-800/70 dark:text-amber-300/70" />
          </FormInput>
          <FormInput inputType="email" placeholder="test@gmail.com">
            <MdOutlineEmail className="text-xl text-neutral-800/70 dark:text-amber-300/70" />
          </FormInput>
          <FormInput inputType="password" placeholder="#####">
            <CgLock className="text-xl text-neutral-800/70 dark:text-amber-300/70" />
          </FormInput>
        </Form>
      </main>
    </>
  );
}
