package helper;

public enum ELocations {
	
	VIENNA(48.2, 16.4),
    PARIS(48.8566, 2.3522),
    LONDON(51.5074, -0.1278),
    NEW_YORK(40.7128, -74.0060),
    TOKYO(35.6895, 139.6917);

	private final double latitude;
	private final double longitude;
	
	ELocations(double lat, double longi) {
		latitude = lat;
		longitude = longi;
	}

	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}
	
	

}
