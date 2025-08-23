package com.google.android.libraries.places.internal;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mm3.C52609q;
import nm3.AbstractC55519p0;
import okio.Utf8;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzoi {
    private static final AbstractC55519p0 zza = AbstractC55519p0.m172975J("applet", "base", "embed", "math", "meta", "object", "svg", "template");
    private static final AbstractC55519p0 zzb = AbstractC55519p0.m172970D("script");
    private static final AbstractC55519p0 zzc = AbstractC55519p0.m172970D("style");
    private static final AbstractC55519p0 zzd = AbstractC55519p0.m172975J("area", "br", "col", "hr", "img", "input", "link", "param", "source", "track", "wbr");
    private static final AbstractC55519p0 zzh;
    private static final AbstractC55519p0 zzi;
    private final String zze;
    private final Map zzf = new LinkedHashMap();
    private final List zzg = new ArrayList();

    static {
        AbstractC55519p0.m172970D("input");
        AbstractC55519p0.m172970D("form");
        AbstractC55519p0.m172970D("script");
        AbstractC55519p0.m172971E("button", "input");
        AbstractC55519p0.m172971E("button", "input");
        zzh = AbstractC55519p0.m172971E(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "area");
        zzi = AbstractC55519p0.m172975J("alternate", "author", "bookmark", "canonical", "cite", "help", IconElement.JSON_PROPERTY_ICON, "license", "next", "prefetch", "dns-prefetch", "prerender", "preconnect", "preload", "prev", ClickstreamConstants.SEARCH_CATEGORY, "subresource");
        AbstractC55519p0.m172970D("form");
        AbstractC55519p0.m172970D("input");
        AbstractC55519p0.m172971E("input", "textarea");
        AbstractC55519p0.m172974H("audio", "img", "input", "source", "video");
        AbstractC55519p0.m172970D("iframe");
    }

    public zzoi(String str) {
        if (!PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX.matches("[a-z0-9-]+")) {
            throw new IllegalArgumentException("Invalid element name \"a\". Only lowercase letters, numbers and '-' allowed.");
        }
        if (zza.contains(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX)) {
            throw new IllegalArgumentException("Element \"a\" is not supported.");
        }
        this.zze = PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX;
    }

    public final zzoi zza(zzok zzokVar) {
        String str;
        AbstractC55519p0 abstractC55519p0 = zzh;
        if (!abstractC55519p0.contains(this.zze) && !this.zze.equals("link")) {
            throw new IllegalArgumentException("Attribute \"href\" with a SafeUrl value can only be used by one of the following elements: ".concat(String.valueOf(abstractC55519p0)));
        }
        if (!this.zze.equals("link") || (str = (String) this.zzf.get("rel")) == null || zzi.contains(str.toLowerCase(Locale.ENGLISH))) {
            this.zzf.put("href", zzahf.zzb(zzokVar.zza(), Utf8.REPLACEMENT_CODE_POINT));
            return this;
        }
        StringBuilder sb4 = new StringBuilder(str.length() + 113);
        sb4.append("SafeUrl values for the href attribute are not allowed on <link rel=");
        sb4.append(str);
        sb4.append(">. Did you intend to use a TrustedResourceUrl?");
        throw new IllegalArgumentException(sb4.toString());
    }

    public final zzoi zzb(String str) {
        Iterator it = Arrays.asList(zzoj.zza(str)).iterator();
        C52609q.m165305z(!zzd.contains(this.zze), "Element \"%s\" is a void element and so cannot have content.", this.zze);
        C52609q.m165305z(!zzb.contains(this.zze), "Element \"%s\" requires SafeScript contents, not SafeHTML or text.", this.zze);
        C52609q.m165305z(!zzc.contains(this.zze), "Element \"%s\" requires SafeStyleSheet contents, not SafeHTML or text.", this.zze);
        while (it.hasNext()) {
            this.zzg.add(((zzoh) it.next()).zza());
        }
        return this;
    }

    public final zzoh zzc() {
        StringBuilder sb4 = new StringBuilder("<");
        sb4.append(this.zze);
        for (Map.Entry entry : this.zzf.entrySet()) {
            sb4.append(" ");
            sb4.append((String) entry.getKey());
            sb4.append("=\"");
            sb4.append(zzof.zza((String) entry.getValue()));
            sb4.append("\"");
        }
        boolean zContains = zzd.contains(this.zze);
        sb4.append(">");
        if (!zContains) {
            Iterator it = this.zzg.iterator();
            while (it.hasNext()) {
                sb4.append((String) it.next());
            }
            sb4.append("</");
            sb4.append(this.zze);
            sb4.append(">");
        }
        return new zzoh(sb4.toString());
    }
}
