package fr1;

import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import o21.AdditionalContext;
import o21.EnumC56844h;
import o21.Event;
import o21.Experience;
import o21.Identifiers;
import o21.ImageGallery;
import o21.ImageListItem;
import o21.ImageScrollSelected;
import o21.ProductListItem;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import u31.EnumC74742f;
import u31.MapPlaceInfoClosed;
import u31.UserInterface;
import v31.EnumC77232f;
import v31.MapPlaceInfoOpened;
import yq1.DynamicMapEventMetadata;

/* compiled from: PlaceCardEvents.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u00020\n*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00020\n*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Ltz2/v;", "Lyq1/b;", Key.METADATA, "", "poiId", "", "Landroid/net/Uri;", "imageIds", "", "currentImageIndex", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lyq1/b;Ljava/lang/String;Ljava/util/List;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lyq1/b;)V", "b", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fr1.b */
/* loaded from: classes18.dex */
public final class C27919b {

    /* compiled from: PlaceCardEvents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fr1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f103355a;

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
            f103355a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m83113a(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull String poiId, List<? extends Uri> list, int i14) {
        EnumC56844h enumC56844h;
        EnumC56844h enumC56844h2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        ImageScrollSelected.Companion companion = ImageScrollSelected.INSTANCE;
        Event event = new Event(null, "map_card", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        Identifiers identifiers = new Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f103355a[pageProductLine.ordinal()]) {
            case 1:
                enumC56844h = EnumC56844h.f225203d;
                enumC56844h2 = enumC56844h;
                break;
            case 2:
                enumC56844h = EnumC56844h.f225207h;
                enumC56844h2 = enumC56844h;
                break;
            case 3:
                enumC56844h = EnumC56844h.f225205f;
                enumC56844h2 = enumC56844h;
                break;
            case 4:
                enumC56844h = EnumC56844h.f225206g;
                enumC56844h2 = enumC56844h;
                break;
            case 5:
                enumC56844h = EnumC56844h.f225204e;
                enumC56844h2 = enumC56844h;
                break;
            case 6:
                enumC56844h = EnumC56844h.f225208i;
                enumC56844h2 = enumC56844h;
                break;
            case 7:
                enumC56844h = EnumC56844h.f225209j;
                enumC56844h2 = enumC56844h;
                break;
            case 8:
                enumC56844h = EnumC56844h.f225211l;
                enumC56844h2 = enumC56844h;
                break;
            default:
                enumC56844h2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m177269a(event, identifiers, new Experience(str, null, enumC56844h2, null, null, 26, null), new AdditionalContext(new ImageListItem[]{new ImageListItem(String.valueOf(list != null ? list.get(i14) : null), i14)}, new ImageGallery("POI images", list != null ? list.size() : 0), null, 4, null), new ProductListItem[]{new ProductListItem(poiId)}).m177268a(), null, 2, null);
    }

    /* renamed from: b */
    public static final void m83114b(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata) {
        EnumC74742f enumC74742f;
        EnumC74742f enumC74742f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        MapPlaceInfoClosed.Companion companion = MapPlaceInfoClosed.INSTANCE;
        u31.Event event = new u31.Event(null, "map_card", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        u31.Identifiers identifiers = new u31.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f103355a[pageProductLine.ordinal()]) {
            case 1:
                enumC74742f = EnumC74742f.f302242d;
                enumC74742f2 = enumC74742f;
                break;
            case 2:
                enumC74742f = EnumC74742f.f302246h;
                enumC74742f2 = enumC74742f;
                break;
            case 3:
                enumC74742f = EnumC74742f.f302244f;
                enumC74742f2 = enumC74742f;
                break;
            case 4:
                enumC74742f = EnumC74742f.f302245g;
                enumC74742f2 = enumC74742f;
                break;
            case 5:
                enumC74742f = EnumC74742f.f302243e;
                enumC74742f2 = enumC74742f;
                break;
            case 6:
                enumC74742f = EnumC74742f.f302247i;
                enumC74742f2 = enumC74742f;
                break;
            case 7:
                enumC74742f = EnumC74742f.f302248j;
                enumC74742f2 = enumC74742f;
                break;
            case 8:
                enumC74742f = EnumC74742f.f302250l;
                enumC74742f2 = enumC74742f;
                break;
            default:
                enumC74742f2 = null;
                break;
        }
        MapPlaceInfoClosed mapPlaceInfoClosedM235020a = companion.m235021a(event, identifiers, new u31.Experience(str, null, enumC74742f2, null, null, 26, null)).m235020a();
        mapPlaceInfoClosedM235020a.m235019a(new u31.AdditionalContext(new UserInterface("map_card_expando", "hours_of_operation")));
        InterfaceC74590v.a.m234668b(interfaceC74590v, mapPlaceInfoClosedM235020a, null, 2, null);
    }

    /* renamed from: c */
    public static final void m83115c(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata) {
        EnumC77232f enumC77232f;
        EnumC77232f enumC77232f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        MapPlaceInfoOpened.Companion companion = MapPlaceInfoOpened.INSTANCE;
        v31.Event event = new v31.Event(null, "map_card", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        v31.Identifiers identifiers = new v31.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f103355a[pageProductLine.ordinal()]) {
            case 1:
                enumC77232f = EnumC77232f.f313810d;
                enumC77232f2 = enumC77232f;
                break;
            case 2:
                enumC77232f = EnumC77232f.f313814h;
                enumC77232f2 = enumC77232f;
                break;
            case 3:
                enumC77232f = EnumC77232f.f313812f;
                enumC77232f2 = enumC77232f;
                break;
            case 4:
                enumC77232f = EnumC77232f.f313813g;
                enumC77232f2 = enumC77232f;
                break;
            case 5:
                enumC77232f = EnumC77232f.f313811e;
                enumC77232f2 = enumC77232f;
                break;
            case 6:
                enumC77232f = EnumC77232f.f313815i;
                enumC77232f2 = enumC77232f;
                break;
            case 7:
                enumC77232f = EnumC77232f.f313816j;
                enumC77232f2 = enumC77232f;
                break;
            case 8:
                enumC77232f = EnumC77232f.f313818l;
                enumC77232f2 = enumC77232f;
                break;
            default:
                enumC77232f2 = null;
                break;
        }
        MapPlaceInfoOpened mapPlaceInfoOpenedM242443a = companion.m242444a(event, identifiers, new v31.Experience(str, null, enumC77232f2, null, null, 26, null)).m242443a();
        mapPlaceInfoOpenedM242443a.m242442a(new v31.AdditionalContext(new v31.UserInterface("map_card_expando", "hours_of_operation")));
        InterfaceC74590v.a.m234668b(interfaceC74590v, mapPlaceInfoOpenedM242443a, null, 2, null);
    }
}
