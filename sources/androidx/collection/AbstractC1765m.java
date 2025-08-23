package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntList.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\u00020\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0007\u0010 \u0012\u0004\b!\u0010\"R\u001c\u0010'\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010\"R\u0011\u0010(\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b$\u0010\u000f\u0082\u0001\u0001)¨\u0006*"}, m122960d2 = {"Landroidx/collection/m;", "", "", "initialCapacity", "<init>", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "d", "()Z", "g", "()I", "", "separator", "prefix", "postfix", "limit", "truncated", "", "e", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[I", "getContent$annotations", "()V", "content", "b", "I", "get_size$annotations", "_size", "size", "Landroidx/collection/d0;", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.m */
/* loaded from: classes.dex */
public abstract class AbstractC1765m {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public int[] content;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public int _size;

    public /* synthetic */ AbstractC1765m(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    /* renamed from: f */
    public static /* synthetic */ String m6149f(AbstractC1765m abstractC1765m, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i15 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i15 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i15 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i15 & 8) != 0) {
            i14 = -1;
        }
        if ((i15 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return abstractC1765m.m6154e(charSequence, charSequence2, charSequence6, i14, charSequence5);
    }

    /* renamed from: a */
    public final int m6150a(int index) {
        if (index >= 0 && index < this._size) {
            return this.content[index];
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Index ");
        sb4.append(index);
        sb4.append(" must be in 0..");
        sb4.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb4.toString());
    }

    /* renamed from: b, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    /* renamed from: c */
    public final int m6152c(int element) {
        int[] iArr = this.content;
        int i14 = this._size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (element == iArr[i15]) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public final boolean m6153d() {
        return this._size == 0;
    }

    @JvmOverloads
    @NotNull
    /* renamed from: e */
    public final String m6154e(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int limit, @NotNull CharSequence truncated) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(prefix);
        int[] iArr = this.content;
        int i14 = this._size;
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                sb4.append(postfix);
                break;
            }
            int i16 = iArr[i15];
            if (i15 == limit) {
                sb4.append(truncated);
                break;
            }
            if (i15 != 0) {
                sb4.append(separator);
            }
            sb4.append(i16);
            i15++;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public boolean equals(Object other) {
        if (other instanceof AbstractC1765m) {
            AbstractC1765m abstractC1765m = (AbstractC1765m) other;
            int i14 = abstractC1765m._size;
            int i15 = this._size;
            if (i14 == i15) {
                int[] iArr = this.content;
                int[] iArr2 = abstractC1765m.content;
                IntRange intRangeM123966D = C41123b.m123966D(0, i15);
                int first = intRangeM123966D.getFirst();
                int last = intRangeM123966D.getLast();
                if (first > last) {
                    return true;
                }
                while (iArr[first] == iArr2[first]) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final int m6155g() {
        if (m6153d()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[this._size - 1];
    }

    public int hashCode() {
        int[] iArr = this.content;
        int i14 = this._size;
        int iHashCode = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode += Integer.hashCode(iArr[i15]) * 31;
        }
        return iHashCode;
    }

    @NotNull
    public String toString() {
        return m6149f(this, null, "[", "]", 0, null, 25, null);
    }

    public AbstractC1765m(int i14) {
        this.content = i14 == 0 ? C1775r.m6228a() : new int[i14];
    }
}
