package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: ObjectList.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJY\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\r2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010\u001f\u0012\u0004\b \u0010!R\u001c\u0010%\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u000b\u0010#\u0012\u0004\b$\u0010!\u0082\u0001\u0001&¨\u0006'"}, m122960d2 = {"Landroidx/collection/s0;", "E", "", "", "initialCapacity", "<init>", "(I)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "b", "(Ljava/lang/Object;)I", "", "separator", "prefix", "postfix", "limit", "truncated", "Lkotlin/Function1;", "transform", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "()I", "other", "equals", "toString", "()Ljava/lang/String;", "", "[Ljava/lang/Object;", "getContent$annotations", "()V", "content", "I", "get_size$annotations", "_size", "Landroidx/collection/l0;", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.s0 */
/* loaded from: classes.dex */
public abstract class AbstractC1778s0<E> {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public Object[] content;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public int _size;

    /* compiled from: ObjectList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"E", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.collection.s0$a */
    public static final class a extends Lambda implements Function1<E, CharSequence> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC1778s0<E> f8596d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC1778s0<E> abstractC1778s0) {
            super(1);
            this.f8596d = abstractC1778s0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(E e14) {
            return e14 == this.f8596d ? "(this)" : String.valueOf(e14);
        }
    }

    public /* synthetic */ AbstractC1778s0(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    /* renamed from: d */
    public static /* synthetic */ String m6237d(AbstractC1778s0 abstractC1778s0, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, Function1 function1, int i15, Object obj) {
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
        if ((i15 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return abstractC1778s0.m6240c(charSequence, charSequence2, charSequence3, i14, charSequence5, function12);
    }

    /* renamed from: a */
    public final boolean m6238a(E element) {
        return m6239b(element) >= 0;
    }

    /* renamed from: b */
    public final int m6239b(E element) {
        int i14 = 0;
        if (element == null) {
            Object[] objArr = this.content;
            int i15 = this._size;
            while (i14 < i15) {
                if (objArr[i14] == null) {
                    return i14;
                }
                i14++;
            }
            return -1;
        }
        Object[] objArr2 = this.content;
        int i16 = this._size;
        while (i14 < i16) {
            if (element.equals(objArr2[i14])) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    @JvmOverloads
    @NotNull
    /* renamed from: c */
    public final String m6240c(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int limit, @NotNull CharSequence truncated, Function1<? super E, ? extends CharSequence> transform) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(prefix);
        Object[] objArr = this.content;
        int i14 = this._size;
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                sb4.append(postfix);
                break;
            }
            Object obj = objArr[i15];
            if (i15 == limit) {
                sb4.append(truncated);
                break;
            }
            if (i15 != 0) {
                sb4.append(separator);
            }
            if (transform == null) {
                sb4.append(obj);
            } else {
                sb4.append(transform.invoke(obj));
            }
            i15++;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public boolean equals(Object other) {
        if (other instanceof AbstractC1778s0) {
            AbstractC1778s0 abstractC1778s0 = (AbstractC1778s0) other;
            int i14 = abstractC1778s0._size;
            int i15 = this._size;
            if (i14 == i15) {
                Object[] objArr = this.content;
                Object[] objArr2 = abstractC1778s0.content;
                IntRange intRangeM123966D = C41123b.m123966D(0, i15);
                int first = intRangeM123966D.getFirst();
                int last = intRangeM123966D.getLast();
                if (first > last) {
                    return true;
                }
                while (Intrinsics.m123810e(objArr[first], objArr2[first])) {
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

    public int hashCode() {
        Object[] objArr = this.content;
        int i14 = this._size;
        int iHashCode = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            Object obj = objArr[i15];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    @NotNull
    public String toString() {
        return m6237d(this, null, "[", "]", 0, null, new a(this), 25, null);
    }

    public AbstractC1778s0(int i14) {
        this.content = i14 == 0 ? C1780t0.f8598a : new Object[i14];
    }
}
