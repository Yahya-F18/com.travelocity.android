package kotlin.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function1;

/* compiled from: _Strings.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010(\n\u0002\b\u0006\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"kotlin/text/StringsKt___StringsKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "", "b", "()Ljava/util/Iterator;", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(C)Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 176)
/* loaded from: classes11.dex */
public final class StringsKt___StringsKt$groupingBy$1 implements Grouping<Character, Object> {

    /* renamed from: a */
    public final /* synthetic */ CharSequence f164510a;

    /* renamed from: b */
    public final /* synthetic */ Function1<Character, Object> f164511b;

    @Override // kotlin.collections.Grouping
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo123290a(Character ch4) {
        return m130367c(ch4.charValue());
    }

    @Override // kotlin.collections.Grouping
    /* renamed from: b */
    public Iterator<Character> mo123291b() {
        return StringsKt__StringsKt.m130341o0(this.f164510a);
    }

    /* renamed from: c */
    public Object m130367c(char element) {
        return this.f164511b.invoke(Character.valueOf(element));
    }
}
