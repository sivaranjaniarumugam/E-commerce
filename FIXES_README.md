# Ecommerce — Spring Boot + Thymeleaf

A small ecommerce web app: admin can add/edit/delete products, users can register,
log in, browse products, and add them to a cart.

## Tech
- Spring Boot 4.0.3, Spring Security, Spring Data JPA, Thymeleaf
- MySQL, Java 17

---

## Before you run

1. **MySQL** must be running, with a database called `ecommerce`:
   ```sql
   CREATE DATABASE IF NOT EXISTS ecommerce;
   ```

2. **Database password** is read from an environment variable (so it is NOT stored
   in the repo). Set it before running:
   - Eclipse: Run → Run Configurations → EcommerceApplication → Environment tab →
     New → Name `DB_PASSWORD`, Value `<your-mysql-password>` (optionally
     `DB_USERNAME`, default is `root`).
   - Command line (Windows): `set DB_PASSWORD=your-mysql-password`

3. **Product images**: copy your `.jpg` files into
   `src/main/resources/static/images/`. The filenames must match the names in
   `config/DataInitializer.java` (e.g. `iPhone 13.jpg`). A `README.txt` in that
   folder lists the expected names.

## Run

```
mvn spring-boot:run
```
or run `EcommerceApplication.java` from your IDE. Then open:

- http://localhost:8080/userlogin  →  log in as **admin / admin123**

On first run the app automatically:
- creates the admin account (admin / admin123)
- seeds 14 sample products (only if the products table is empty)

## URLs
- `/userlogin` – login
- `/register` – register a new user
- `/home` – add product form (admin only)
- `/products` – product list
- `/product/{id}` – product detail
- `/product/edit/{id}` – edit product (admin only)
- `/viewcart` – cart (USER role)

---

## What was fixed (from the original)
1. Product list showed nothing — `${Products}` → `${products}`, and the template
   file `Productlist.html` (capital P) renamed to `productlist.html` to match the
   controller's returned view name (matters on Linux servers).
2. Add Product form posted to `action="abc"` and the error path returned a
   non-existent `addproduct` view. Fixed action to `/products/add` and error view
   to `index`.
3. Edit form looped over a list instead of the single `product`, used `${p.pname}`
   (field is `name`), had field name `pname` (didn't bind), and posted to `/abc`.
   Rewritten to post to `/product/edit/{id}`.
4. Login/Register returned 403 — forms used plain `action="..."` which omits the
   CSRF token. Switched all POST forms to `th:action` so the token is injected.
5. Missing templates `register.html` and `admin.html` created.
6. Product images use `th:src="@{'/images/' + ${p.image}}"`.

## Added for deployment
- `DataInitializer` now seeds sample products on first run.
- `application.properties` reads the DB password from `${DB_PASSWORD}` instead of
  hardcoding it.
- `.gitignore` excludes `target/` and IDE files.

---

## Push to GitHub
Run these from this folder (the one containing `pom.xml`):
```
git init
git add .
git commit -m "Spring Boot ecommerce project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```
