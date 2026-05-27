import { BiUser } from "react-icons/bi";
import Header from "../components/Header";
import Form from "../features/login-signup/Form";
import FormInput from "../features/login-signup/FormInput";
import { CgLock } from "react-icons/cg";

export default function Login() {
  return (
    <>
      <Header showBackButton={true} pContent="Login" />
      <main className="min-h-screen overflow-y-scroll lg:overflow-hidden pt-40 sm:pt-24 lg:pt-18">
        <Form
          url="/signup"
          text="You don't have an account?"
          buttonTitle="Login"
          linkTitle="Signup"
        >
          <FormInput inputType="text" placeholder="Username">
            <BiUser className="text-xl text-neutral-800/70 dark:text-amber-300/70" />
          </FormInput>
          <FormInput inputType="password" placeholder="#####">
            <CgLock className="text-xl text-neutral-800/70 dark:text-amber-300/70" />
          </FormInput>
        </Form>
      </main>
    </>
  );
}
