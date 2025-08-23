package ar1;

import com.expedia.android.maps.api.EGCameraState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l31.EnumC42936e;
import l31.Event;
import l31.Experience;
import l31.Identifiers;
import l31.MapDialogOpened;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p31.EnumC59421f;
import p31.MapMessagePresented;
import p31.MapObj;
import q31.EnumC61912f;
import q31.MapMessageSelected;
import t31.EnumC71602f;
import t31.MapPlaceAdded;
import tz2.InterfaceC74590v;
import w31.EnumC78807f;
import w31.MapPlaceRemoved;
import yq1.C85917e;
import yq1.DynamicMapEventMetadata;

/* compiled from: CustomPlaceEvents.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\n\u0010\t\u001a3\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014*\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltz2/v;", "Lyq1/b;", Key.METADATA, "", "b", "(Ltz2/v;Lyq1/b;)V", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "suggestionV4", PhoneLaunchActivity.TAG, "(Ltz2/v;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;Lyq1/b;)V", "e", "Lcom/expedia/android/maps/api/EGCameraState;", "cameraState", "", "", "qualifiers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lyq1/b;Lcom/expedia/android/maps/api/EGCameraState;Ljava/util/Set;)V", "d", "(Ltz2/v;Lyq1/b;Lcom/expedia/android/maps/api/EGCameraState;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;)Ljava/util/Map;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ar1.a */
/* loaded from: classes18.dex */
public final class C5115a {

    /* compiled from: CustomPlaceEvents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ar1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27770a;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206403g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206405i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[xx1.f206407k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[xx1.f206410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f27770a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> m24100a(com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4 r5) {
        /*
            java.lang.String r0 = r5.getGaiaId()
            r1 = 1
            if (r0 == 0) goto L9
            r0 = r1
            goto La
        L9:
            r0 = 0
        La:
            r2 = 0
            if (r0 == 0) goto L20
            java.lang.String r3 = r5.getGaiaId()
            if (r3 != 0) goto L2a
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction r3 = r5.getGooglePrediction()
            if (r3 == 0) goto L1e
            java.lang.String r3 = r3.getPlaceId()
            goto L2a
        L1e:
            r3 = r2
            goto L2a
        L20:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction r3 = r5.getGooglePrediction()
            if (r3 == 0) goto L1e
            java.lang.String r3 = r3.getPlaceId()
        L2a:
            if (r0 == 0) goto L2f
            java.lang.String r4 = "GAIA"
            goto L31
        L2f:
            java.lang.String r4 = "Google"
        L31:
            if (r0 == 0) goto L40
            com.eg.shareduicomponents.common.typeahead.typeaheadservice.RegionNames r5 = r5.getRegionNames()
            if (r5 == 0) goto L3e
            java.lang.String r5 = r5.getShortestRegionName(r1)
            goto L4a
        L3e:
            r5 = r2
            goto L4a
        L40:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction r5 = r5.getGooglePrediction()
            if (r5 == 0) goto L3e
            java.lang.String r5 = r5.getDescription()
        L4a:
            if (r3 == 0) goto L69
            if (r5 == 0) goto L69
            java.lang.String r0 = "SUGGESTION_ID"
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r0, r3)
            java.lang.String r1 = "SEARCH_TYPE"
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r1, r4)
            java.lang.String r2 = "SEARCH_DETAIL"
            kotlin.Pair r5 = kotlin.TuplesKt.m122991a(r2, r5)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r0, r1, r5}
            java.util.Map r5 = kotlin.collections.C41077t.m123594n(r5)
            return r5
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ar1.C5115a.m24100a(com.eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4):java.util.Map");
    }

    /* renamed from: b */
    public static final void m24101b(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata) {
        EnumC42936e enumC42936e;
        EnumC42936e enumC42936e2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        MapDialogOpened.Companion companion = MapDialogOpened.INSTANCE;
        Event event = new Event(null, "maps", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        Identifiers identifiers = new Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f27770a[pageProductLine.ordinal()]) {
            case 1:
                enumC42936e = EnumC42936e.f171155d;
                enumC42936e2 = enumC42936e;
                break;
            case 2:
                enumC42936e = EnumC42936e.f171159h;
                enumC42936e2 = enumC42936e;
                break;
            case 3:
                enumC42936e = EnumC42936e.f171157f;
                enumC42936e2 = enumC42936e;
                break;
            case 4:
                enumC42936e = EnumC42936e.f171158g;
                enumC42936e2 = enumC42936e;
                break;
            case 5:
                enumC42936e = EnumC42936e.f171156e;
                enumC42936e2 = enumC42936e;
                break;
            case 6:
                enumC42936e = EnumC42936e.f171160i;
                enumC42936e2 = enumC42936e;
                break;
            case 7:
                enumC42936e = EnumC42936e.f171161j;
                enumC42936e2 = enumC42936e;
                break;
            case 8:
                enumC42936e = EnumC42936e.f171163l;
                enumC42936e2 = enumC42936e;
                break;
            default:
                enumC42936e2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m135444a(event, identifiers, new Experience(str, null, enumC42936e2, null, null, 26, null)).m135443a(), null, 2, null);
    }

    /* renamed from: c */
    public static final void m24102c(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull EGCameraState cameraState, @NotNull Set<String> qualifiers) {
        EnumC59421f enumC59421f;
        EnumC59421f enumC59421f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        MapMessagePresented.Companion companion = MapMessagePresented.INSTANCE;
        p31.Event event = new p31.Event(null, "maps", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        p31.Identifiers identifiers = new p31.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f27770a[pageProductLine.ordinal()]) {
            case 1:
                enumC59421f = EnumC59421f.f236062d;
                enumC59421f2 = enumC59421f;
                break;
            case 2:
                enumC59421f = EnumC59421f.f236066h;
                enumC59421f2 = enumC59421f;
                break;
            case 3:
                enumC59421f = EnumC59421f.f236064f;
                enumC59421f2 = enumC59421f;
                break;
            case 4:
                enumC59421f = EnumC59421f.f236065g;
                enumC59421f2 = enumC59421f;
                break;
            case 5:
                enumC59421f = EnumC59421f.f236063e;
                enumC59421f2 = enumC59421f;
                break;
            case 6:
                enumC59421f = EnumC59421f.f236067i;
                enumC59421f2 = enumC59421f;
                break;
            case 7:
                enumC59421f = EnumC59421f.f236068j;
                enumC59421f2 = enumC59421f;
                break;
            case 8:
                enumC59421f = EnumC59421f.f236070l;
                enumC59421f2 = enumC59421f;
                break;
            default:
                enumC59421f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m185858a(event, identifiers, new p31.Experience(str, null, enumC59421f2, null, null, 26, null)).m185857b(new MapObj(Float.valueOf(cameraState.getZoomLevel()), C85917e.m269751f(cameraState.getBounds().getBounds()), (String[]) qualifiers.toArray(new String[0]), Double.valueOf(cameraState.getCenter().getLatitude()), Double.valueOf(cameraState.getCenter().getLongitude()))).m185856a(), null, 2, null);
    }

    /* renamed from: d */
    public static final void m24103d(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull EGCameraState cameraState) {
        EnumC61912f enumC61912f;
        EnumC61912f enumC61912f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        MapMessageSelected.Companion companion = MapMessageSelected.INSTANCE;
        q31.Event event = new q31.Event(null, "maps", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        q31.Identifiers identifiers = new q31.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f27770a[pageProductLine.ordinal()]) {
            case 1:
                enumC61912f = EnumC61912f.f246184d;
                enumC61912f2 = enumC61912f;
                break;
            case 2:
                enumC61912f = EnumC61912f.f246188h;
                enumC61912f2 = enumC61912f;
                break;
            case 3:
                enumC61912f = EnumC61912f.f246186f;
                enumC61912f2 = enumC61912f;
                break;
            case 4:
                enumC61912f = EnumC61912f.f246187g;
                enumC61912f2 = enumC61912f;
                break;
            case 5:
                enumC61912f = EnumC61912f.f246185e;
                enumC61912f2 = enumC61912f;
                break;
            case 6:
                enumC61912f = EnumC61912f.f246189i;
                enumC61912f2 = enumC61912f;
                break;
            case 7:
                enumC61912f = EnumC61912f.f246190j;
                enumC61912f2 = enumC61912f;
                break;
            case 8:
                enumC61912f = EnumC61912f.f246192l;
                enumC61912f2 = enumC61912f;
                break;
            default:
                enumC61912f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m193143a(event, identifiers, new q31.Experience(str, null, enumC61912f2, null, null, 26, null)).m193142b(new q31.MapObj(Float.valueOf(cameraState.getZoomLevel()), Double.valueOf(cameraState.getCenter().getLatitude()), Double.valueOf(cameraState.getCenter().getLongitude()), C85917e.m269751f(cameraState.getBounds().getBounds()))).m193141a(), null, 2, null);
    }

    /* renamed from: e */
    public static final void m24104e(@NotNull InterfaceC74590v interfaceC74590v, @NotNull SuggestionV4 suggestionV4, DynamicMapEventMetadata dynamicMapEventMetadata) {
        EnumC71602f enumC71602f;
        EnumC71602f enumC71602f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        Map<String, String> mapM24100a = m24100a(suggestionV4);
        if (mapM24100a != null) {
            MapPlaceAdded.Companion companion = MapPlaceAdded.INSTANCE;
            t31.Event event = new t31.Event(null, "maps", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
            t31.Identifiers identifiers = new t31.Identifiers(null, null, 3, null);
            String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
            if (pageName == null) {
                pageName = "";
            }
            String str = pageName;
            xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
            switch (pageProductLine == null ? -1 : a.f27770a[pageProductLine.ordinal()]) {
                case 1:
                    enumC71602f = EnumC71602f.f286966d;
                    enumC71602f2 = enumC71602f;
                    break;
                case 2:
                    enumC71602f = EnumC71602f.f286970h;
                    enumC71602f2 = enumC71602f;
                    break;
                case 3:
                    enumC71602f = EnumC71602f.f286968f;
                    enumC71602f2 = enumC71602f;
                    break;
                case 4:
                    enumC71602f = EnumC71602f.f286969g;
                    enumC71602f2 = enumC71602f;
                    break;
                case 5:
                    enumC71602f = EnumC71602f.f286967e;
                    enumC71602f2 = enumC71602f;
                    break;
                case 6:
                    enumC71602f = EnumC71602f.f286971i;
                    enumC71602f2 = enumC71602f;
                    break;
                case 7:
                    enumC71602f = EnumC71602f.f286972j;
                    enumC71602f2 = enumC71602f;
                    break;
                case 8:
                    enumC71602f = EnumC71602f.f286974l;
                    enumC71602f2 = enumC71602f;
                    break;
                default:
                    enumC71602f2 = null;
                    break;
            }
            InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m223483a(event, identifiers, new t31.Experience(str, null, enumC71602f2, null, null, 26, null), new t31.MapObj((String) C41077t.m123591k(mapM24100a, "SUGGESTION_ID"), (String) C41077t.m123591k(mapM24100a, "SEARCH_TYPE"), (String) C41077t.m123591k(mapM24100a, "SEARCH_DETAIL"), null, 8, null)).m223482a(), null, 2, null);
        }
    }

    /* renamed from: f */
    public static final void m24105f(@NotNull InterfaceC74590v interfaceC74590v, @NotNull SuggestionV4 suggestionV4, DynamicMapEventMetadata dynamicMapEventMetadata) {
        EnumC78807f enumC78807f;
        EnumC78807f enumC78807f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        Map<String, String> mapM24100a = m24100a(suggestionV4);
        if (mapM24100a != null) {
            MapPlaceRemoved.Companion companion = MapPlaceRemoved.INSTANCE;
            w31.Event event = new w31.Event(null, "maps", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
            w31.Identifiers identifiers = new w31.Identifiers(null, null, 3, null);
            String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
            if (pageName == null) {
                pageName = "";
            }
            String str = pageName;
            xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
            switch (pageProductLine == null ? -1 : a.f27770a[pageProductLine.ordinal()]) {
                case 1:
                    enumC78807f = EnumC78807f.f323382d;
                    enumC78807f2 = enumC78807f;
                    break;
                case 2:
                    enumC78807f = EnumC78807f.f323386h;
                    enumC78807f2 = enumC78807f;
                    break;
                case 3:
                    enumC78807f = EnumC78807f.f323384f;
                    enumC78807f2 = enumC78807f;
                    break;
                case 4:
                    enumC78807f = EnumC78807f.f323385g;
                    enumC78807f2 = enumC78807f;
                    break;
                case 5:
                    enumC78807f = EnumC78807f.f323383e;
                    enumC78807f2 = enumC78807f;
                    break;
                case 6:
                    enumC78807f = EnumC78807f.f323387i;
                    enumC78807f2 = enumC78807f;
                    break;
                case 7:
                    enumC78807f = EnumC78807f.f323388j;
                    enumC78807f2 = enumC78807f;
                    break;
                case 8:
                    enumC78807f = EnumC78807f.f323390l;
                    enumC78807f2 = enumC78807f;
                    break;
                default:
                    enumC78807f2 = null;
                    break;
            }
            InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m247464a(event, identifiers, new w31.Experience(str, null, enumC78807f2, null, null, 26, null), new w31.MapObj((String) C41077t.m123591k(mapM24100a, "SUGGESTION_ID"), (String) C41077t.m123591k(mapM24100a, "SEARCH_TYPE"), (String) C41077t.m123591k(mapM24100a, "SEARCH_DETAIL"))).m247463a(), null, 2, null);
        }
    }
}
