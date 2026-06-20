package proyectopoo.temas;
import com.formdev.flatlaf.FlatLightLaf;

public class OrangeLight
	extends FlatLightLaf
{
	public static final String NAME = "OrangeLight";

	public static boolean setup() {
		return setup( new OrangeLight() );
	}

	public static void installLafInfo() {
		installLafInfo( NAME, OrangeLight.class );
	}

    @Override
	public String getName() {
		return NAME;
	}
}
