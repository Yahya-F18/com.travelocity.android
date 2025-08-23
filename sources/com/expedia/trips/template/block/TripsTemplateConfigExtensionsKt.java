package com.expedia.trips.template.block;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import bx2.EnumC7191a;
import com.expedia.trips.provider.TripsTemplateProviderViewModel;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import rw3.C66195b1;
import rw3.C66271q2;
import rw3.C66302x2;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;
import vz2.AbstractC78634e;

/* compiled from: TripsTemplateConfigExtensions.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\":\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0005*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"(\u0010\f\u001a\u00020\t*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"*\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"(\u0010\u0013\u001a\u00020\u0010*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"*\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\"(\u0010\u0019\u001a\u00020\u0016*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"(\u0010\u001b\u001a\u00020\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000e\"(\u0010\u001d\u001a\u00020\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000e\"*\u0010\u001f\u001a\u0004\u0018\u00010\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000e\"(\u0010!\u001a\u00020\t*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u000b\".\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u0005*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"(\u0010'\u001a\u00020\t*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u000b\"(\u0010+\u001a\u00020(*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"(\u0010/\u001a\u00020,*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"*\u00101\u001a\u0004\u0018\u00010\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u000e\"(\u00103\u001a\u00020\u0004*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u000e¨\u00064"}, m122960d2 = {"Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "", "", "", "getTripItemGroups", "(Ljava/util/Map;)[Ljava/util/Map;", "tripItemGroups", "", "getRequired", "(Ljava/util/Map;)Z", "required", "getBatchKey", "(Ljava/util/Map;)Ljava/lang/String;", "batchKey", "Lvz2/e;", "getBatching", "(Ljava/util/Map;)Lvz2/e;", "batching", "getTabId", "tabId", "Lbx2/a;", "getToolbarMode", "(Ljava/util/Map;)Lbx2/a;", "toolbarMode", "getSurveyContext", "surveyContext", "getDestinationContext", "destinationContext", "getScreen", "screen", "getPerformanceTracked", "performanceTracked", "Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "getExposures", "(Ljava/util/Map;)[Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "exposures", "getTitleSegment", "titleSegment", "Landroidx/compose/ui/c;", "getAlignment", "(Ljava/util/Map;)Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/foundation/layout/g$m;", "getArrangement", "(Ljava/util/Map;)Landroidx/compose/foundation/layout/g$m;", "arrangement", "getReferredSource", "referredSource", "getTripType", "tripType", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateConfigExtensionsKt {

    @NotNull
    private static final AbstractC70099b json = C70127v.m218836b(null, new Function1() { // from class: com.expedia.trips.template.block.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TripsTemplateConfigExtensionsKt.json$lambda$0((C70105e) obj);
        }
    }, 1, null);

    @NotNull
    public static final InterfaceC3070c getAlignment(Map<String, String> map) {
        String lowerCase = null;
        String str = map != null ? map.get("position") : null;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.m123810e(lowerCase, "bottom") ? InterfaceC3070c.INSTANCE.m12799b() : InterfaceC3070c.INSTANCE.m12810m();
    }

    @NotNull
    public static final C2008g.m getArrangement(Map<String, String> map) {
        String lowerCase = null;
        String str = map != null ? map.get("position") : null;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.m123810e(lowerCase, "bottom") ? C2008g.f10113a.m7420a() : C2008g.f10113a.m7427h();
    }

    public static final String getBatchKey(Map<String, String> map) {
        if (map != null) {
            return map.get("batchKey");
        }
        return null;
    }

    @NotNull
    public static final AbstractC78634e getBatching(Map<String, String> map) {
        String str;
        if (map != null && (str = map.get("batchKey")) != null) {
            if (StringsKt.m130339n0(str)) {
                str = null;
            }
            if (str != null) {
                return new AbstractC78634e.Key(str);
            }
        }
        return AbstractC78634e.b.f322201b;
    }

    @NotNull
    public static final String getDestinationContext(Map<String, String> map) {
        String str = map != null ? map.get("destinationContext") : null;
        return str == null ? "" : str;
    }

    @NotNull
    public static final TripsTemplateProviderViewModel.Exposure[] getExposures(Map<String, String> map) {
        String str = map != null ? map.get("exposures") : null;
        try {
            AbstractC70099b abstractC70099b = json;
            if (str == null) {
                str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            abstractC70099b.getSerializersModule();
            return (TripsTemplateProviderViewModel.Exposure[]) abstractC70099b.mo175548b(new C66271q2(Reflection.m123839c(TripsTemplateProviderViewModel.Exposure.class), TripsTemplateProviderViewModel.Exposure.INSTANCE.serializer()), str);
        } catch (Exception unused) {
            return new TripsTemplateProviderViewModel.Exposure[0];
        }
    }

    public static final boolean getPerformanceTracked(Map<String, String> map) {
        String orDefault;
        if (map == null || (orDefault = map.getOrDefault("performanceTracked", "false")) == null) {
            return false;
        }
        return Boolean.parseBoolean(orDefault);
    }

    public static final String getReferredSource(Map<String, String> map) {
        if (map != null) {
            return map.get("referredSource");
        }
        return null;
    }

    public static final boolean getRequired(Map<String, String> map) {
        return Boolean.parseBoolean(map != null ? map.get("required") : null);
    }

    public static final String getScreen(Map<String, String> map) {
        if (map != null) {
            return map.getOrDefault("screen", null);
        }
        return null;
    }

    @NotNull
    public static final String getSurveyContext(Map<String, String> map) {
        String str = map != null ? map.get("surveyContext") : null;
        return str == null ? "" : str;
    }

    public static final String getTabId(Map<String, String> map) {
        if (map != null) {
            return map.get("tabId");
        }
        return null;
    }

    public static final boolean getTitleSegment(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("segments")) == null) {
            return false;
        }
        return StringsKt.m130301U(str, "page-title", false, 2, null);
    }

    @NotNull
    public static final EnumC7191a getToolbarMode(Map<String, String> map) {
        String str;
        EnumC7191a enumC7191aValueOf;
        return (map == null || (str = map.get("toolbarMode")) == null || (enumC7191aValueOf = EnumC7191a.valueOf(str)) == null) ? EnumC7191a.f37430d : enumC7191aValueOf;
    }

    @NotNull
    public static final Map<String, String>[] getTripItemGroups(Map<String, String> map) {
        if (map == null) {
            map = C41077t.m123590j();
        }
        String str = map.get("groups");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        if (str == null) {
            str = "[{}]";
        }
        companion.getSerializersModule();
        KClass kClassM123839c = Reflection.m123839c(Map.class);
        C66302x2 c66302x2 = C66302x2.f265857a;
        return (Map[]) companion.mo175548b(new C66271q2(kClassM123839c, new C66195b1(c66302x2, c66302x2)), str);
    }

    @NotNull
    public static final String getTripType(Map<String, String> map) {
        String str = map != null ? map.get("tripType") : null;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        return Unit.f159932a;
    }
}
