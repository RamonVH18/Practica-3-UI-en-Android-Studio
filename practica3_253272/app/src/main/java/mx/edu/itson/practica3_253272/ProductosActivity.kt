package mx.edu.itson.practica3_253272

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductosActivity : AppCompatActivity() {
    var menu: ArrayList<Product> = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_productos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var menuOption: String? = intent.getStringExtra("menuType")
        agregarProductos(menuOption)
        var imagen: ImageView = findViewById(R.id.imageView)

        when(menuOption) {
            "Antojitos"->{
                imagen.setImageResource(R.drawable.antojitos)
            }
            "Especialidades"->{
                imagen.setImageResource(R.drawable.especialidades)
            }
            "Combinations"->{
                imagen.setImageResource(R.drawable.combinations)
            }
            "Tortas"->{
                imagen.setImageResource(R.drawable.tortas)
            }
            "Sopas"->{
                imagen.setImageResource(R.drawable.sopas)
            }
            "Drinks"->{
                imagen.setImageResource(R.drawable.drinks)
            }
        }

        var listview: ListView = findViewById(R.id.litview) as ListView

        var adaptador : AdaptadorProductos = AdaptadorProductos(this, menu)
        listview.adapter = adaptador
    }

    fun agregarProductos(option:String?) {
        when(option) {
            "Antojitos"->{
                menu.add(Product("Quesadillas", R.drawable.quesadillas, "Rellenas con su carne favorita, servidas con ensalada. Filled with your choice of meat, served with salad.", 5.69))
                menu.add(Product("Huaraches", R.drawable.huaraches, "Tortilla gruesa con frijoles, tu carne favorita, lechuga, queso fresco y crema. Big Thick tortilla with beans, your choice of meat.", 11.49))
                menu.add(Product("Gringas", R.drawable.gringas, "Tortilla de harina con queso, carne al pastor y piña. Flour tortilla with cheese marinated pork and pineapple", 8.39))
                menu.add(Product("Sincronizadas", R.drawable.sincronizadas, "Tortilla de harina rellena con queso y jamon. Se sirve con lechuga, crema y guacamole. Sandwich of Two four tortillas", 7.99))
                menu.add(Product("Sopes", R.drawable.sopes, "Tortilla gruesa cubierta de frijoles, tu carne favorita, lechuga, queso fresco y crema. Fried thick tortilla with beans, your choice of meat, lettuce, fresh cheese, and sour cream.", 3.99))
                menu.add(Product("Tostadas", R.drawable.tostadas, "Tortilla frita con frijoles, tu carne favorita, lechuga, queso fresco, crema y jitomate. Fried tortilla with beans, your choice of meat, lettuce, fresh cheese, sour cream and tomatoes.", 4.59))
            }
            "Especialidades"->{
                menu.add(Product("Mojarra Frita", R.drawable.mojarra, "Tilapia frita servida con lechuga, cebolla, jitomate, aguacate y tortillas. Fried tilapia served with lettuce, onions, tomatoes, avocado and tortillas.", 17.99 ))
                menu.add(Product("Ceviche", R.drawable.ceviche, "Servido totopos, cebolla frita, arroz, lechuga y pico de gallo. Served with chips, grill onions, rice, lettuce and pico de gallo.", 6.99 ))
                menu.add(Product("Botana de Camarones", R.drawable.botanacamarones, "Sin descripcion", 19.99 ))
                menu.add(Product("Mojarra Frita", R.drawable.coctel, "shrimp, octopus, pico de gallo, avocado, lime and coctel sauce. served cold.", 21.99 ))
            }
            "Combinations"-> {
                menu.add(Product("Traditional Taco Combo", R.drawable.combinationtaco, "Tortilla de maíz y tu carne favorita. Servido con arroz y frijoles. Corn taco, your choice of meat, served with rice and beans.", 6.99 ))
                menu.add(Product("Mexican Burritos", R.drawable.cominationburros, "Tu carne favorita en una tortilla grande de harina rellena con cebolla frita, pico de gallo,  sour cream, frijoles y acompañado de arroz. Your choice of meat on a big burrito made of flour tortilla with rice, beans, lettuce, grilled onions, pico de gallo, and sour cream.", 13.69 ))
                menu.add(Product("Los Portales Burrito", R.drawable.burritosportales, "Large flour tortilla filled with grilled cactus, steak, pastor (seasoned pork), grilled onions, rice and beans. Served with a side of lettuce salad, tomatoes, sour cream and guacamole.", 14.59 ))
                menu.add(Product("Cinco", R.drawable.cinco, "One hard sell taco with your choice of meat, lettuce and cheese. One burrito with your choice of meat, pico de gallo, sour cream, and beans. Served with rice and beans.", 10.99 ))
                menu.add(Product("Burrito Pepe", R.drawable.burritopepe, "Flour tortilla filled with your choice of meat with beans, lettuce, sour cream, guacamole and pico de gallo. Served with a side of rice.", 10.99 ))
                menu.add(Product("Fajita Quesadilla", R.drawable.fajitaquesadilla, "Quesadilla extra grande (10 inches), rellena con tu carne favorita, cebolla asada, chile morron. Servida con arroz, frijoles, lechuga, crema y pico de gallo. 10 inches quesadilla filled with your choice of meat, cooked with grilled onions, banana peppers and tomatoes. Served with rice, beas, lettuce, sour cream and pico de gallo.", 14.59 ))
            }
            "Tortas"-> {
                menu.add(Product("Torta Regular", R.drawable.torta, "All tortas come with lettuce, onions, tomatoes, avocado, sour cream, jalapeno pepper and your choice of meat.", 13.39 ))
                menu.add(Product("Milanesa de Res Torta", R.drawable.tortamilanesa, "Breaded steak", 13.99 ))
                menu.add(Product("Torta Cubana", R.drawable.tortacubana, "Chorizo, asada, jamon, pastor y queso. Mexican sausage, steak, marinated pork, ham, and cheese.", 14.49 ))
                menu.add(Product("Torta Mixta", R.drawable.tortamixta, "Chorizo, asada y pastor. Mexican sausage, steak and marinated por.", 13.99 ))
                menu.add(Product("Small Mexican Torta", R.drawable.smallmexican, "Bolillo bread sandwich with your of meat, shredded lettuce, avocado, tomato, onion and sour cream.", 11.99 ))
            }
            "Sopas"-> {
                menu.add(Product("Caldo de Res", R.drawable.caldores, "Beef ribs and chuck stew with corn, potato, chayote (squash family), cabage, cilantro, onion, zuccini, carrots, lime, and tortillas. DO NOT FORGET OUR SALSA BAR TO MAKE IT MORE FLAVORFULL ", 8.39 ))
                menu.add(Product("Pozole", R.drawable.pozole, "WEDNSDAY - SUNDAY Pork ribs and bonston butt stew with homminy and oregano. DO NOT FORGET OUR SALSA BAR TO MAKE IT MORE FLAVORFULL. ", 7.99 ))
                menu.add(Product("Menudo", R.drawable.menudo, "MENUDO Ancestral broth, silky tripe, come together in a bowl that tastes like Sunday mornings, family kitchens, and stories passed down through generations.", 13.99 ))
                menu.add(Product("Caldo de Camaron", R.drawable.caldocamaron, "Shrimp soup", 13.99 ))
                menu.add(Product("Sopa de mariscos", R.drawable.sopamariscos, "Seafood soup", 21.99 ))
            }
            "Drinks"-> {
                menu.add(Product("Jarritos", R.drawable.jarritos, "Sin descripcion", 2.75 ))
                menu.add(Product("Cubetazo", R.drawable.cubetazo, "Sin descripcion", 50.99 ))
                menu.add(Product("Corona", R.drawable.mexicanbeer, "Sin descripcion", 5.49 ))
                menu.add(Product("Cubeta six", R.drawable.cubetasix, "Sin descripcion", 54.99 ))
                menu.add(Product("CaguaMiller", R.drawable.caguama, "Sin descripcion", 9.99 ))
                menu.add(Product("Michelada", R.drawable.caguamamichelada, "Sin descripcion", 10.99 ))
            }
        }
    }

    private class AdaptadorProductos: BaseAdapter {
        var producto= ArrayList<Product>()
        var contexto: Context?=null

        constructor(contexto: Context,producto: ArrayList<Product>){
            this.producto=producto
            this.contexto=contexto
        }

        override fun getCount(): Int {
            return producto.size
        }

        override fun getItem(position: Int): Any {
            return producto[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            var prod=producto [position]
            var inflador= LayoutInflater.from(contexto)
            var vista= inflador.inflate(R.layout.producto_view, null)

            var imagen=vista.findViewById(R.id.producto_img) as ImageView
            var nombre=vista.findViewById(R.id.producto_nombre) as TextView
            var desc=vista.findViewById(R.id.producto_desc) as TextView
            var precio=vista.findViewById(R.id.producto_precio) as TextView

            imagen.setImageResource(prod.image)
            nombre.setText(prod.name)
            desc.setText(prod.description)
            precio.setText("$${prod.price}")
            return vista
        }

    }
}