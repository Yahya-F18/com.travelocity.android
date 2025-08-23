package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import tw3.C74352q0;

/* compiled from: JsonElement.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lsw3/w;", "Lsw3/g0;", "", "body", "", "isString", "Lpw3/f;", "coerceToInlineType", "<init>", "(Ljava/lang/Object;ZLpw3/f;)V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Z", "k", "()Z", "e", "Lpw3/f;", "j", "()Lpw3/f;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "b", "content", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw3.w */
/* loaded from: classes11.dex */
public final class C70128w extends AbstractC70110g0 {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isString;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC61517f coerceToInlineType;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String content;

    public /* synthetic */ C70128w(Object obj, boolean z14, InterfaceC61517f interfaceC61517f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z14, (i14 & 4) != 0 ? null : interfaceC61517f);
    }

    @Override // sw3.AbstractC70110g0
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getContent() {
        return this.content;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C70128w.class != other.getClass()) {
            return false;
        }
        C70128w c70128w = (C70128w) other;
        return getIsString() == c70128w.getIsString() && Intrinsics.m123810e(getContent(), c70128w.getContent());
    }

    public int hashCode() {
        return (Boolean.hashCode(getIsString()) * 31) + getContent().hashCode();
    }

    /* renamed from: j, reason: from getter */
    public final InterfaceC61517f getCoerceToInlineType() {
        return this.coerceToInlineType;
    }

    /* renamed from: k, reason: from getter */
    public boolean getIsString() {
        return this.isString;
    }

    @Override // sw3.AbstractC70110g0
    @NotNull
    public String toString() {
        if (!getIsString()) {
            return getContent();
        }
        StringBuilder sb4 = new StringBuilder();
        C74352q0.m234279c(sb4, getContent());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C70128w(@NotNull Object body, boolean z14, InterfaceC61517f interfaceC61517f) {
        super(null);
        Intrinsics.checkNotNullParameter(body, "body");
        this.isString = z14;
        this.coerceToInlineType = interfaceC61517f;
        this.content = body.toString();
        if (interfaceC61517f != null && !interfaceC61517f.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
