package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Place details used to render a map marker and its information popup.
 */
public final class OrtKartenEintrag
{
	private final long id;
	private final String name;
	private final String beschreibung;
	private final String bundesland;
	private final String kategorie;
	private final String pinFarbe;
	private final double breitengrad;
	private final double laengengrad;
	private final Set<String> aktivitaeten;

	private OrtKartenEintrag(Builder builder)
	{
		id = builder.id;
		name = builder.name;
		beschreibung = builder.beschreibung;
		bundesland = builder.bundesland;
		kategorie = builder.kategorie;
		pinFarbe = builder.pinFarbe;
		breitengrad = builder.breitengrad;
		laengengrad = builder.laengengrad;
		aktivitaeten = Collections.unmodifiableSet(new LinkedHashSet<>(builder.aktivitaeten));
	}

	public long getId()
	{
		return id;
	}

	public String getName()
	{
		return name;
	}

	public String getBeschreibung()
	{
		return beschreibung;
	}

	public String getBundesland()
	{
		return bundesland;
	}

	public String getKategorie()
	{
		return kategorie;
	}

	public String getPinFarbe()
	{
		return pinFarbe;
	}

	public double getBreitengrad()
	{
		return breitengrad;
	}

	public double getLaengengrad()
	{
		return laengengrad;
	}

	public List<String> getAktivitaeten()
	{
		return Collections.unmodifiableList(new ArrayList<>(aktivitaeten));
	}

	public static final class Builder
	{
		private final long id;
		private final String name;
		private final String beschreibung;
		private final String bundesland;
		private final String kategorie;
		private final String pinFarbe;
		private final double breitengrad;
		private final double laengengrad;
		private final Set<String> aktivitaeten = new LinkedHashSet<>();

		public Builder(long id, String name, String beschreibung, String bundesland, String kategorie,
				String pinFarbe, double breitengrad, double laengengrad)
		{
			this.id = id;
			this.name = name;
			this.beschreibung = beschreibung;
			this.bundesland = bundesland;
			this.kategorie = kategorie;
			this.pinFarbe = pinFarbe;
			this.breitengrad = breitengrad;
			this.laengengrad = laengengrad;
		}

		public void addAktivitaet(String name)
		{
			if (name != null && !name.trim().isEmpty())
			{
				aktivitaeten.add(name.trim());
			}
		}

		public OrtKartenEintrag build()
		{
			return new OrtKartenEintrag(this);
		}
	}
}
