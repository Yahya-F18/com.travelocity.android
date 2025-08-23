package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p626u.C74597d;

/* compiled from: CircularIntArray.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Landroidx/collection/e;", "", "", "minCapacity", "<init>", "(I)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "()I", "b", "()V", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "[I", "elements", "I", "head", "tail", "capacityBitmask", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.e */
/* loaded from: classes.dex */
public final class C1749e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] elements;

    /* renamed from: b, reason: from kotlin metadata */
    public int head;

    /* renamed from: c, reason: from kotlin metadata */
    public int tail;

    /* renamed from: d, reason: from kotlin metadata */
    public int capacityBitmask;

    @JvmOverloads
    public C1749e() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public final void m6033a(int element) {
        int[] iArr = this.elements;
        int i14 = this.tail;
        iArr[i14] = element;
        int i15 = this.capacityBitmask & (i14 + 1);
        this.tail = i15;
        if (i15 == this.head) {
            m6035c();
        }
    }

    /* renamed from: b */
    public final void m6034b() {
        this.tail = this.head;
    }

    /* renamed from: c */
    public final void m6035c() {
        int[] iArr = this.elements;
        int length = iArr.length;
        int i14 = this.head;
        int i15 = length - i14;
        int i16 = length << 1;
        if (i16 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i16];
        ArraysKt___ArraysJvmKt.m123152j(iArr, iArr2, 0, i14, length);
        ArraysKt___ArraysJvmKt.m123152j(this.elements, iArr2, i15, 0, this.head);
        this.elements = iArr2;
        this.head = 0;
        this.tail = length;
        this.capacityBitmask = i16 - 1;
    }

    /* renamed from: d */
    public final boolean m6036d() {
        return this.head == this.tail;
    }

    /* renamed from: e */
    public final int m6037e() {
        int i14 = this.head;
        if (i14 == this.tail) {
            C1751f c1751f = C1751f.f8522a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i15 = this.elements[i14];
        this.head = (i14 + 1) & this.capacityBitmask;
        return i15;
    }

    @JvmOverloads
    public C1749e(int i14) {
        if (!(i14 >= 1)) {
            C74597d.m234685a("capacity must be >= 1");
        }
        if (!(i14 <= 1073741824)) {
            C74597d.m234685a("capacity must be <= 2^30");
        }
        i14 = Integer.bitCount(i14) != 1 ? Integer.highestOneBit(i14 - 1) << 1 : i14;
        this.capacityBitmask = i14 - 1;
        this.elements = new int[i14];
    }

    public /* synthetic */ C1749e(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 8 : i14);
    }
}
