import { useState } from "react";
import API from "../api/axios";

import {
  Container,
  Paper,
  Typography,
  TextField,
  Button
} from "@mui/material";

export default function Login() {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const login = async () => {

    try {

      const res = await API.post(
        "/auth/login",
        {
          email,
          password
        }
      );

      localStorage.setItem(
        "token",
        res.data
      );

      alert("Login Success");

    } catch {

      alert("Login Failed");
    }
  };

  return (
    <Container maxWidth="sm">

      <Paper
        elevation={5}
        sx={{
          p: 4,
          mt: 10
        }}
      >

        <Typography
          variant="h4"
          gutterBottom
        >
          Login
        </Typography>

        <TextField
          fullWidth
          label="Email"
          margin="normal"
          onChange={(e) =>
            setEmail(e.target.value)
          }
        />

        <TextField
          fullWidth
          type="password"
          label="Password"
          margin="normal"
          onChange={(e) =>
            setPassword(e.target.value)
          }
        />

        <Button
          variant="contained"
          fullWidth
          sx={{ mt: 2 }}
          onClick={login}
        >
          Login
        </Button>

      </Paper>

    </Container>
  );
}