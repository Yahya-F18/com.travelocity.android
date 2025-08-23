package wc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;
import yc3.AbstractC85220d;

/* compiled from: EGDSMenuItemAttributes.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\n\u000eB\u001d\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lwc3/b;", "", "", "resource", "", "contentDescription", "<init>", "(ILjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwc3/b$a;", "Lwc3/b$b;", "Lwc3/b$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wc3.b */
/* loaded from: classes7.dex */
public abstract class AbstractC79166b {

    /* renamed from: c */
    public static final int f326105c = 0;

    /* renamed from: a, reason: from kotlin metadata */
    public final int resource;

    /* renamed from: b, reason: from kotlin metadata */
    public final String contentDescription;

    /* compiled from: EGDSMenuItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lwc3/b$b;", "Lwc3/b;", "", "resource", "", "contentDescription", "<init>", "(ILjava/lang/String;)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wc3.b$b */
    public static final class b extends AbstractC79166b {

        /* renamed from: d */
        public static final int f326110d = 0;

        public /* synthetic */ b(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str);
        }

        public b(int i14, String str) {
            super(i14, str, null);
        }
    }

    /* compiled from: EGDSMenuItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lwc3/b$c;", "Lwc3/b;", "Lyc3/d;", "d", "Lyc3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyc3/d;", "size", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wc3.b$c */
    public static final class c extends AbstractC79166b {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final AbstractC85220d size;

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AbstractC85220d getSize() {
            return this.size;
        }
    }

    public /* synthetic */ AbstractC79166b(int i14, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str);
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final int getResource() {
        return this.resource;
    }

    /* compiled from: EGDSMenuItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lwc3/b$a;", "Lwc3/b;", "", "resource", "Lpc3/a;", "size", "", "contentDescription", "<init>", "(ILpc3/a;Ljava/lang/String;)V", "d", "Lpc3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpc3/a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wc3.b$a */
    public static final class a extends AbstractC79166b {

        /* renamed from: e */
        public static final int f326108e = 0;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final EnumC59867a size;

        public /* synthetic */ a(int i14, EnumC59867a enumC59867a, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? EnumC59867a.f237976g : enumC59867a, (i15 & 4) != 0 ? null : str);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC59867a getSize() {
            return this.size;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, @NotNull EnumC59867a size, String str) {
            super(i14, str, null);
            Intrinsics.checkNotNullParameter(size, "size");
            this.size = size;
        }
    }

    public AbstractC79166b(int i14, String str) {
        this.resource = i14;
        this.contentDescription = str;
    }
}
