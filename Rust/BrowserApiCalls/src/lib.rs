

mod ClinvarApi;


pub fn hello() {

    println!("Hi from RUST!")
}


#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn it_works() {
        hello()
    }
}
