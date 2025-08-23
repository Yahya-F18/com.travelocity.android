package sc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.LodgingBadgeData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.AdTransparencyTrigger;

/* compiled from: MosaicImageData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\r\t\u000bB%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"Lsc2/l;", "", "", "url", "Lsc2/m;", "type", "contentDescription", "<init>", "(Ljava/lang/String;Lsc2/m;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "Lsc2/m;", "()Lsc2/m;", "Lsc2/l$a;", "Lsc2/l$b;", "Lsc2/l$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sc2.l */
/* loaded from: classes19.dex */
public abstract class AbstractC68228l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC68229m type;

    /* renamed from: c, reason: from kotlin metadata */
    public final String contentDescription;

    public /* synthetic */ AbstractC68228l(String str, EnumC68229m enumC68229m, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, enumC68229m, str2);
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC68229m getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* compiled from: MosaicImageData.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsc2/l$a;", "Lsc2/l;", "", "url", "Lsc2/m;", "type", "contentDescription", "imageId", "header", "<init>", "(Ljava/lang/String;Lsc2/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "d", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.l$a */
    public static final class a extends AbstractC68228l {

        /* renamed from: d, reason: from kotlin metadata */
        public final String imageId;

        /* renamed from: e, reason: from kotlin metadata */
        public final String header;

        public /* synthetic */ a(String str, EnumC68229m enumC68229m, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? EnumC68229m.f273032d : enumC68229m, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4);
        }

        /* renamed from: d, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: e, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String url, @NotNull EnumC68229m type, String str, String str2, String str3) {
            super(url, type, str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            this.imageId = str2;
            this.header = str3;
        }
    }

    /* compiled from: MosaicImageData.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lsc2/l$b;", "Lsc2/l;", "", "url", "Lsc2/m;", "type", "contentDescription", "placeholderUrl", "<init>", "(Ljava/lang/String;Lsc2/m;Ljava/lang/String;Ljava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.l$b */
    public static final class b extends AbstractC68228l {

        /* renamed from: d, reason: from kotlin metadata */
        public final String placeholderUrl;

        public /* synthetic */ b(String str, EnumC68229m enumC68229m, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? EnumC68229m.f273032d : enumC68229m, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3);
        }

        /* renamed from: d, reason: from getter */
        public final String getPlaceholderUrl() {
            return this.placeholderUrl;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String url, @NotNull EnumC68229m type, String str, String str2) {
            super(url, type, str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            this.placeholderUrl = str2;
        }
    }

    /* compiled from: MosaicImageData.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsc2/l$c;", "Lsc2/l;", "", "url", "Lsc2/m;", "type", "contentDescription", "Lz20/d;", "adTransparencyTrigger", "Led2/a;", "adBadge", "<init>", "(Ljava/lang/String;Lsc2/m;Ljava/lang/String;Lz20/d;Led2/a;)V", "d", "Lz20/d;", "e", "()Lz20/d;", "Led2/a;", "()Led2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.l$c */
    public static final class c extends AbstractC68228l {

        /* renamed from: d, reason: from kotlin metadata */
        public final AdTransparencyTrigger adTransparencyTrigger;

        /* renamed from: e, reason: from kotlin metadata */
        public final LodgingBadgeData adBadge;

        public /* synthetic */ c(String str, EnumC68229m enumC68229m, String str2, AdTransparencyTrigger adTransparencyTrigger, LodgingBadgeData lodgingBadgeData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? EnumC68229m.f273035g : enumC68229m, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : adTransparencyTrigger, (i14 & 16) != 0 ? null : lodgingBadgeData);
        }

        /* renamed from: d, reason: from getter */
        public final LodgingBadgeData getAdBadge() {
            return this.adBadge;
        }

        /* renamed from: e, reason: from getter */
        public final AdTransparencyTrigger getAdTransparencyTrigger() {
            return this.adTransparencyTrigger;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String url, @NotNull EnumC68229m type, String str, AdTransparencyTrigger adTransparencyTrigger, LodgingBadgeData lodgingBadgeData) {
            super(url, type, str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            this.adTransparencyTrigger = adTransparencyTrigger;
            this.adBadge = lodgingBadgeData;
        }
    }

    public AbstractC68228l(String str, EnumC68229m enumC68229m, String str2) {
        this.url = str;
        this.type = enumC68229m;
        this.contentDescription = str2;
    }
}
