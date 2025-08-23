package p306i1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageVector.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002By\b\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u0010(R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b2\u00106R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105R\u0011\u00109\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b8\u0010 ¨\u0006:"}, m122960d2 = {"Li1/i;", "Li1/k;", "", "", "name", "", "rotation", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Li1/e;", "clipPathData", "children", "<init>", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "j", "(I)Li1/k;", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "e", "F", "q", "()F", PhoneLaunchActivity.TAG, "o", "g", "p", "h", "s", "i", "t", Defaults.ABLY_VERSION_PARAM, "k", "w", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "u", "size", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i1.i */
/* loaded from: classes.dex */
public final class C33478i extends AbstractC33480k implements Iterable<AbstractC33480k>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: e, reason: from kotlin metadata */
    public final float rotation;

    /* renamed from: f, reason: from kotlin metadata */
    public final float pivotX;

    /* renamed from: g, reason: from kotlin metadata */
    public final float pivotY;

    /* renamed from: h, reason: from kotlin metadata */
    public final float scaleX;

    /* renamed from: i, reason: from kotlin metadata */
    public final float scaleY;

    /* renamed from: j, reason: from kotlin metadata */
    public final float translationX;

    /* renamed from: k, reason: from kotlin metadata */
    public final float translationY;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC33474e> clipPathData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC33480k> children;

    /* compiled from: ImageVector.kt */
    @Metadata(m122959d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"i1/i$a", "", "Li1/k;", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li1/k;", "d", "Ljava/util/Iterator;", "getIt", "()Ljava/util/Iterator;", "it", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i1.i$a */
    public static final class a implements Iterator<AbstractC33480k>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Iterator<AbstractC33480k> it;

        public a(C33478i c33478i) {
            this.it = c33478i.children.iterator();
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC33480k next() {
            return this.it.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.it.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C33478i() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof C33478i)) {
            C33478i c33478i = (C33478i) other;
            return Intrinsics.m123810e(this.name, c33478i.name) && this.rotation == c33478i.rotation && this.pivotX == c33478i.pivotX && this.pivotY == c33478i.pivotY && this.scaleX == c33478i.scaleX && this.scaleY == c33478i.scaleY && this.translationX == c33478i.translationX && this.translationY == c33478i.translationY && Intrinsics.m123810e(this.clipPathData, c33478i.clipPathData) && Intrinsics.m123810e(this.children, c33478i.children);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((this.name.hashCode() * 31) + Float.hashCode(this.rotation)) * 31) + Float.hashCode(this.pivotX)) * 31) + Float.hashCode(this.pivotY)) * 31) + Float.hashCode(this.scaleX)) * 31) + Float.hashCode(this.scaleY)) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY)) * 31) + this.clipPathData.hashCode()) * 31) + this.children.hashCode();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<AbstractC33480k> iterator() {
        return new a(this);
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC33480k m99328j(int index) {
        return this.children.get(index);
    }

    @NotNull
    /* renamed from: k */
    public final List<AbstractC33474e> m99329k() {
        return this.clipPathData;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: o, reason: from getter */
    public final float getPivotX() {
        return this.pivotX;
    }

    /* renamed from: p, reason: from getter */
    public final float getPivotY() {
        return this.pivotY;
    }

    /* renamed from: q, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    /* renamed from: s, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* renamed from: t, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* renamed from: u */
    public final int m99336u() {
        return this.children.size();
    }

    /* renamed from: v, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    /* renamed from: w, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    public /* synthetic */ C33478i(String str, float f14, float f15, float f16, float f17, float f18, float f19, float f24, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? 0.0f : f14, (i14 & 4) != 0 ? 0.0f : f15, (i14 & 8) != 0 ? 0.0f : f16, (i14 & 16) != 0 ? 1.0f : f17, (i14 & 32) != 0 ? 1.0f : f18, (i14 & 64) != 0 ? 0.0f : f19, (i14 & 128) != 0 ? 0.0f : f24, (i14 & 256) != 0 ? C33479j.m99343d() : list, (i14 & 512) != 0 ? C41063f.m123527n() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C33478i(@NotNull String str, float f14, float f15, float f16, float f17, float f18, float f19, float f24, @NotNull List<? extends AbstractC33474e> list, @NotNull List<? extends AbstractC33480k> list2) {
        super(null);
        this.name = str;
        this.rotation = f14;
        this.pivotX = f15;
        this.pivotY = f16;
        this.scaleX = f17;
        this.scaleY = f18;
        this.translationX = f19;
        this.translationY = f24;
        this.clipPathData = list;
        this.children = list2;
    }
}
