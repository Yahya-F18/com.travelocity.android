package p003a1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: Autofill.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u0014B9\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006$"}, m122960d2 = {"La1/h;", "", "", "La1/j;", "autofillTypes", "Ld1/i;", "boundingBox", "Lkotlin/Function1;", "", "", "onFill", "<init>", "(Ljava/util/List;Ld1/i;Lkotlin/jvm/functions/Function1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Ld1/i;", "d", "()Ld1/i;", "g", "(Ld1/i;)V", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "I", "e", "id", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a1.h */
/* loaded from: classes.dex */
public final class C0099h {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f407f = 8;

    /* renamed from: g */
    public static int f408g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<EnumC0101j> autofillTypes;

    /* renamed from: b, reason: from kotlin metadata */
    public C21063i boundingBox;

    /* renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> onFill;

    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    /* compiled from: Autofill.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"La1/h$a;", "", "<init>", "()V", "", "b", "()I", "previousId", "I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a1.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m288b() {
            int i14;
            synchronized (this) {
                C0099h.f408g++;
                i14 = C0099h.f408g;
            }
            return i14;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0099h(@NotNull List<? extends EnumC0101j> list, C21063i c21063i, Function1<? super String, Unit> function1) {
        this.autofillTypes = list;
        this.boundingBox = c21063i;
        this.onFill = function1;
        this.id = INSTANCE.m288b();
    }

    @NotNull
    /* renamed from: c */
    public final List<EnumC0101j> m282c() {
        return this.autofillTypes;
    }

    /* renamed from: d, reason: from getter */
    public final C21063i getBoundingBox() {
        return this.boundingBox;
    }

    /* renamed from: e, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0099h)) {
            return false;
        }
        C0099h c0099h = (C0099h) other;
        return Intrinsics.m123810e(this.autofillTypes, c0099h.autofillTypes) && Intrinsics.m123810e(this.boundingBox, c0099h.boundingBox) && this.onFill == c0099h.onFill;
    }

    /* renamed from: f */
    public final Function1<String, Unit> m285f() {
        return this.onFill;
    }

    /* renamed from: g */
    public final void m286g(C21063i c21063i) {
        this.boundingBox = c21063i;
    }

    public int hashCode() {
        int iHashCode = this.autofillTypes.hashCode() * 31;
        C21063i c21063i = this.boundingBox;
        int iHashCode2 = (iHashCode + (c21063i != null ? c21063i.hashCode() : 0)) * 31;
        Function1<String, Unit> function1 = this.onFill;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public /* synthetic */ C0099h(List list, C21063i c21063i, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? null : c21063i, function1);
    }
}
