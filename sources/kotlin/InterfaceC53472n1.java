package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61734f;

/* compiled from: CompositionLocalMap.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u00052\u00020\u0006:\u0001\u0012J/\u0010\t\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m122960d2 = {"Ln0/n1;", "Lq0/f;", "Ln0/o;", "", "Ln0/j3;", "Ln0/r;", "Ln0/p;", Element.JSON_PROPERTY_KEY, "value", "m", "(Ln0/o;Ln0/j3;)Ln0/n1;", "Ln0/n1$a;", "builder", "()Ln0/n1$a;", "T", "i", "(Ln0/o;)Ljava/lang/Object;", "currentValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.n1 */
/* loaded from: classes.dex */
public interface InterfaceC53472n1 extends InterfaceC61734f<AbstractC53474o<Object>, InterfaceC53456j3<Object>>, InterfaceC53486r, InterfaceC53478p {

    /* compiled from: CompositionLocalMap.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0001J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Ln0/n1$a;", "Lq0/f$a;", "Ln0/o;", "", "Ln0/j3;", "Ln0/n1;", "build", "()Ln0/n1;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.n1$a */
    public interface a extends InterfaceC61734f.a<AbstractC53474o<Object>, InterfaceC53456j3<Object>> {
        @Override // p523q0.InterfaceC61734f.a
        @NotNull
        InterfaceC61734f<AbstractC53474o<Object>, InterfaceC53456j3<Object>> build();
    }

    @Override // p523q0.InterfaceC61734f
    @NotNull
    InterfaceC61734f.a<AbstractC53474o<Object>, InterfaceC53456j3<Object>> builder();

    @Override // kotlin.InterfaceC53478p
    /* renamed from: i */
    default <T> T mo167573i(@NotNull AbstractC53474o<T> abstractC53474o) {
        return (T) C53490s.m167611b(this, abstractC53474o);
    }

    @NotNull
    /* renamed from: m */
    InterfaceC53472n1 mo167574m(@NotNull AbstractC53474o<Object> key, @NotNull InterfaceC53456j3<Object> value);
}
