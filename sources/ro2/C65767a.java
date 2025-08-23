package ro2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import l10.EgdsSearchFormInputField;
import org.jetbrains.annotations.NotNull;
import sb3.Option;
import yp2.C85877f;

/* compiled from: CabinClass.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lro2/a;", "", "Ll10/q1;", "cabinClassFragment", "<init>", "(Ll10/q1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll10/q1;", "()Ll10/q1;", "Ln0/i1;", "Lsb3/t;", "b", "Ln0/i1;", "()Ln0/i1;", "cabinClassSelectedOption", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.a */
/* loaded from: classes2.dex */
public final class C65767a {

    /* renamed from: a, reason: from kotlin metadata */
    public final EgdsSearchFormInputField cabinClassFragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Option> cabinClassSelectedOption;

    public C65767a(EgdsSearchFormInputField egdsSearchFormInputField) {
        this.cabinClassFragment = egdsSearchFormInputField;
        InterfaceC53449i1<Option> interfaceC53449i1M167685f = C53513x2.m167685f(new Option("", ""), null, 2, null);
        this.cabinClassSelectedOption = interfaceC53449i1M167685f;
        interfaceC53449i1M167685f.setValue(C85877f.m269614c(egdsSearchFormInputField));
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormInputField getCabinClassFragment() {
        return this.cabinClassFragment;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<Option> m206365b() {
        return this.cabinClassSelectedOption;
    }
}
