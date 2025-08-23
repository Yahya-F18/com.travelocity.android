package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;

/* compiled from: JsonPath.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003R\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Ltw3/w;", "", "<init>", "()V", "Lpw3/f;", "sd", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g", "(I)V", Element.JSON_PROPERTY_KEY, PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)V", "d", "b", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "toString", "e", "", "[Ljava/lang/Object;", "currentObjectPath", "", "[I", "indicies", "I", "currentDepth", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.w */
/* loaded from: classes11.dex */
public final class C74363w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Object[] currentObjectPath = new Object[8];

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] indicies;

    /* renamed from: c, reason: from kotlin metadata */
    public int currentDepth;

    /* compiled from: JsonPath.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ltw3/w$a;", "", "<init>", "()V", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.w$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f300370a = new a();
    }

    public C74363w() {
        int[] iArr = new int[8];
        for (int i14 = 0; i14 < 8; i14++) {
            iArr[i14] = -1;
        }
        this.indicies = iArr;
        this.currentDepth = -1;
    }

    @NotNull
    /* renamed from: a */
    public final String m234324a() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("$");
        int i14 = this.currentDepth + 1;
        for (int i15 = 0; i15 < i14; i15++) {
            Object obj = this.currentObjectPath[i15];
            if (obj instanceof InterfaceC61517f) {
                InterfaceC61517f interfaceC61517f = (InterfaceC61517f) obj;
                if (!Intrinsics.m123810e(interfaceC61517f.mo192113h(), AbstractC61525n.b.f244616a)) {
                    int i16 = this.indicies[i15];
                    if (i16 >= 0) {
                        sb4.append(TypeaheadConstants.DOT_VALUE);
                        sb4.append(interfaceC61517f.mo192111f(i16));
                    }
                } else if (this.indicies[i15] != -1) {
                    sb4.append("[");
                    sb4.append(this.indicies[i15]);
                    sb4.append("]");
                }
            } else if (obj != a.f300370a) {
                sb4.append("[");
                sb4.append("'");
                sb4.append(obj);
                sb4.append("'");
                sb4.append("]");
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: b */
    public final void m234325b() {
        int i14 = this.currentDepth;
        int[] iArr = this.indicies;
        if (iArr[i14] == -2) {
            iArr[i14] = -1;
            this.currentDepth = i14 - 1;
        }
        int i15 = this.currentDepth;
        if (i15 != -1) {
            this.currentDepth = i15 - 1;
        }
    }

    /* renamed from: c */
    public final void m234326c(@NotNull InterfaceC61517f sd4) {
        Intrinsics.checkNotNullParameter(sd4, "sd");
        int i14 = this.currentDepth + 1;
        this.currentDepth = i14;
        if (i14 == this.currentObjectPath.length) {
            m234328e();
        }
        this.currentObjectPath[i14] = sd4;
    }

    /* renamed from: d */
    public final void m234327d() {
        int[] iArr = this.indicies;
        int i14 = this.currentDepth;
        if (iArr[i14] == -2) {
            this.currentObjectPath[i14] = a.f300370a;
        }
    }

    /* renamed from: e */
    public final void m234328e() {
        int i14 = this.currentDepth * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.currentObjectPath, i14);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.currentObjectPath = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.indicies, i14);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.indicies = iArrCopyOf;
    }

    /* renamed from: f */
    public final void m234329f(Object key) {
        int[] iArr = this.indicies;
        int i14 = this.currentDepth;
        if (iArr[i14] != -2) {
            int i15 = i14 + 1;
            this.currentDepth = i15;
            if (i15 == this.currentObjectPath.length) {
                m234328e();
            }
        }
        Object[] objArr = this.currentObjectPath;
        int i16 = this.currentDepth;
        objArr[i16] = key;
        this.indicies[i16] = -2;
    }

    /* renamed from: g */
    public final void m234330g(int index) {
        this.indicies[this.currentDepth] = index;
    }

    @NotNull
    public String toString() {
        return m234324a();
    }
}
