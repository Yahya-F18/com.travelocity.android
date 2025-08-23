package com.p063eg.shareduicomponents.flights.internal.flightsPhrase;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.l81;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsPhraseTextNode;

/* compiled from: FlightsPhraseTextNode.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lwr/ic;", "data", "Lkotlin/Pair;", "", "Lmd3/c;", "style", "", "b", "(Ljava/lang/String;Lwr/ic;Lkotlin/Pair;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.a0 */
/* loaded from: classes19.dex */
public final class C9227a0 {
    /* renamed from: b */
    public static final void m36282b(@NotNull String text, @NotNull final FlightsPhraseTextNode data, @NotNull final Pair<Integer, ? extends EnumC52075c> style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1957078194);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(style) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = text;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1957078194, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseTextNode (FlightsPhraseTextNode.kt:11)");
            }
            str = text;
            C9251y.m36323b(str, (l81) CollectionsKt.firstOrNull(data.m254383a()), style.m122971f(), style.m122970e(), interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9227a0.m36283c(str, data, style, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m36283c(String str, FlightsPhraseTextNode flightsPhraseTextNode, Pair pair, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36282b(str, flightsPhraseTextNode, pair, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
