import { useState } from "react";
import API from "../api/axios";

import {
  Container,
  Paper,
  Typography,
  TextField,
  Button
} from "@mui/material";

export default function Register() {

  const [form, setForm] =
    useState({});

  const register = async () => {

    await API.post(
      "/auth/register",
      form
    );

    alert("Registered");
  };

  return (
    <Container maxWidth="sm">

      <Paper
        elevation={4}
        sx={{
          p: 4,
          mt: 5
        }}
      >

        <Typography variant="h4">
          Register
        </Typography>

        <TextField
          fullWidth
          label="Name"
          margin="normal"
          onChange={(e) =>
            setForm({
              ...form,
              name: e.target.value
            })
          }
        />

        <TextField
          fullWidth
          label="Email"
          margin="normal"
          onChange={(e) =>
            setForm({
              ...form,
              email: e.target.value
            })
          }
        />

        <TextField
          fullWidth
          label="Address"
          margin="normal"
          onChange={(e) =>
            setForm({
              ...form,
              address: e.target.value
            })
          }
        />

        <TextField
          fullWidth
          type="password"
          label="Password"
          margin="normal"
          onChange={(e) =>
            setForm({
              ...form,
              password: e.target.value
            })
          }
        />

        <Button
          variant="contained"
          fullWidth
          onClick={register}
        >
          Register
        </Button>

      </Paper>

    </Container>
  );
}