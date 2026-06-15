import Navbar from "../components/Navbar";

import {
  Container,
  Paper,
  Grid,
  Typography
} from "@mui/material";

export default function AdminDashboard() {

  return (
    <>
      <Navbar />

      <Container sx={{ mt: 4 }}>

        <Grid container spacing={3}>

          <Grid item xs={4}>
            <Paper sx={{ p: 3 }}>
              <Typography variant="h5">
                Total Users
              </Typography>
              <Typography variant="h3">
                50
              </Typography>
            </Paper>
          </Grid>

          <Grid item xs={4}>
            <Paper sx={{ p: 3 }}>
              <Typography variant="h5">
                Total Stores
              </Typography>
              <Typography variant="h3">
                20
              </Typography>
            </Paper>
          </Grid>

          <Grid item xs={4}>
            <Paper sx={{ p: 3 }}>
              <Typography variant="h5">
                Ratings
              </Typography>
              <Typography variant="h3">
                120
              </Typography>
            </Paper>
          </Grid>

        </Grid>

      </Container>
    </>
  );
}