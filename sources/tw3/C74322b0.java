package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import rw3.C66300x0;
import sw3.AbstractC70099b;
import sw3.AbstractC70110g0;
import sw3.AbstractC70113i;
import sw3.C70098a0;
import sw3.C70104d0;
import sw3.C70114i0;
import sw3.C70116k;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Ltw3/b0;", "Ltw3/c;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/d0;", "value", "", "polymorphicDiscriminator", "Lpw3/f;", "polyDescriptor", "<init>", "(Lsw3/b;Lsw3/d0;Ljava/lang/String;Lpw3/f;)V", "descriptor", "", "E", "(Lpw3/f;)I", "", "F", "()Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "f0", "(Lpw3/f;I)Ljava/lang/String;", "tag", "Lsw3/i;", "l0", "(Ljava/lang/String;)Lsw3/i;", "Lqw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/c;", "", "b", "(Lpw3/f;)V", "D0", "(Lpw3/f;ILjava/lang/String;)Z", "C0", "(Lpw3/f;I)Z", "g", "Lsw3/d0;", "E0", "()Lsw3/d0;", "h", "Lpw3/f;", "i", "I", "position", "j", "Z", "forceNull", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.b0 */
/* loaded from: classes11.dex */
public class C74322b0 extends AbstractC74323c {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C70104d0 value;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC61517f polyDescriptor;

    /* renamed from: i, reason: from kotlin metadata */
    public int position;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean forceNull;

    public /* synthetic */ C74322b0(AbstractC70099b abstractC70099b, C70104d0 c70104d0, String str, InterfaceC61517f interfaceC61517f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC70099b, c70104d0, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : interfaceC61517f);
    }

    /* renamed from: C0 */
    public final boolean m234164C0(InterfaceC61517f descriptor, int index) {
        boolean z14 = (getJson().getConfiguration().getExplicitNulls() || descriptor.mo192115j(index) || !descriptor.mo192109d(index).mo192107b()) ? false : true;
        this.forceNull = z14;
        return z14;
    }

    /* renamed from: D0 */
    public final boolean m234165D0(InterfaceC61517f descriptor, int index, String tag) {
        AbstractC70099b json = getJson();
        boolean zMo192115j = descriptor.mo192115j(index);
        InterfaceC61517f interfaceC61517fMo192109d = descriptor.mo192109d(index);
        if (zMo192115j && !interfaceC61517fMo192109d.mo192107b() && (mo234167l0(tag) instanceof C70098a0)) {
            return true;
        }
        if (!Intrinsics.m123810e(interfaceC61517fMo192109d.getKind(), AbstractC61524m.b.f244614a) || (interfaceC61517fMo192109d.mo192107b() && (mo234167l0(tag) instanceof C70098a0))) {
            return false;
        }
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        AbstractC70110g0 abstractC70110g0 = abstractC70113iMo234167l0 instanceof AbstractC70110g0 ? (AbstractC70110g0) abstractC70113iMo234167l0 : null;
        String strM218802f = abstractC70110g0 != null ? C70116k.m218802f(abstractC70110g0) : null;
        if (strM218802f == null) {
            return false;
        }
        return C74361v.m234317i(interfaceC61517fMo192109d, json, strM218802f) == -3 && (zMo192115j || (!json.getConfiguration().getExplicitNulls() && interfaceC61517fMo192109d.mo192107b()));
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            int i14 = this.position;
            this.position = i14 + 1;
            String strMo207586Z = mo207586Z(descriptor, i14);
            int i15 = this.position - 1;
            this.forceNull = false;
            if (mo234168z0().containsKey(strMo207586Z) || m234164C0(descriptor, i15)) {
                if (!this.configuration.getCoerceInputValues() || !m234165D0(descriptor, i15, strMo207586Z)) {
                    return i15;
                }
            }
        }
        return -1;
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: E0, reason: from getter and merged with bridge method [inline-methods] */
    public C70104d0 getValue() {
        return this.value;
    }

    @Override // tw3.AbstractC74323c, qw3.InterfaceC63335e
    /* renamed from: F */
    public boolean mo196927F() {
        return !this.forceNull && super.mo196927F();
    }

    @Override // tw3.AbstractC74323c, qw3.InterfaceC63333c
    /* renamed from: b */
    public void mo196932b(@NotNull InterfaceC61517f descriptor) {
        Set<String> setM123637m;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.configuration.getIgnoreUnknownKeys() || (descriptor.getKind() instanceof AbstractC61515d)) {
            return;
        }
        C74361v.m234321m(descriptor, getJson());
        if (this.configuration.getUseAlternativeNames()) {
            Set<String> setM207886a = C66300x0.m207886a(descriptor);
            Map map = (Map) C70114i0.m218794a(getJson()).m234274a(descriptor, C74361v.m234315g());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = C41081x.m123629e();
            }
            setM123637m = C41082y.m123637m(setM207886a, setKeySet);
        } else {
            setM123637m = C66300x0.m207886a(descriptor);
        }
        for (String str : mo234168z0().keySet()) {
            if (!setM123637m.contains(str) && !Intrinsics.m123810e(str, getPolymorphicDiscriminator())) {
                throw C74357t.m234295g(str, mo234168z0().toString());
            }
        }
    }

    @Override // tw3.AbstractC74323c, qw3.InterfaceC63335e
    @NotNull
    /* renamed from: c */
    public InterfaceC63333c mo196933c(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor != this.polyDescriptor) {
            return super.mo196933c(descriptor);
        }
        AbstractC70099b json = getJson();
        AbstractC70113i abstractC70113iM234173m0 = m234173m0();
        String serialName = this.polyDescriptor.getSerialName();
        if (abstractC70113iM234173m0 instanceof C70104d0) {
            return new C74322b0(json, (C70104d0) abstractC70113iM234173m0, getPolymorphicDiscriminator(), this.polyDescriptor);
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70104d0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iM234173m0.getClass()).mo123794y() + " as the serialized body of " + serialName + " at element: " + m207799i0(), abstractC70113iM234173m0.toString());
    }

    @Override // rw3.AbstractC66260o1
    @NotNull
    /* renamed from: f0 */
    public String mo207796f0(@NotNull InterfaceC61517f descriptor, int index) {
        Object next;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        C74361v.m234321m(descriptor, getJson());
        String strMo192111f = descriptor.mo192111f(index);
        if (!this.configuration.getUseAlternativeNames() || mo234168z0().keySet().contains(strMo192111f)) {
            return strMo192111f;
        }
        Map<String, Integer> mapM234313e = C74361v.m234313e(getJson(), descriptor);
        Iterator<T> it = mo234168z0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = mapM234313e.get((String) next);
            if (num != null && num.intValue() == index) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strMo192111f;
    }

    @Override // tw3.AbstractC74323c
    @NotNull
    /* renamed from: l0 */
    public AbstractC70113i mo234167l0(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (AbstractC70113i) C41077t.m123591k(mo234168z0(), tag);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74322b0(@NotNull AbstractC70099b json, @NotNull C70104d0 value, String str, InterfaceC61517f interfaceC61517f) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.polyDescriptor = interfaceC61517f;
    }
}
