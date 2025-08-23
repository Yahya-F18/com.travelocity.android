package kotlin;

import java.util.List;
import kotlin.C7394j;
import kotlin.C7420w;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "Lc2/m;", "Lc2/u0;", "typefaceRequest", "Lc2/j;", "asyncTypefaceCache", "Lc2/k0;", "platformFontLoader", "Lkotlin/Function1;", "", "createDefaultTypeface", "Lkotlin/Pair;", "b", "(Ljava/util/List;Lc2/u0;Lc2/j;Lc2/k0;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.v */
/* loaded from: classes.dex */
public final class C7418v {
    /* renamed from: b */
    public static final Pair<List<InterfaceC7400m>, Object> m31167b(List<? extends InterfaceC7400m> list, TypefaceRequest typefaceRequest, C7394j c7394j, InterfaceC7397k0 interfaceC7397k0, Function1<? super TypefaceRequest, ? extends Object> function1) {
        Object result;
        Object objM122974b;
        Object result2;
        int size = list.size();
        List listM123533t = null;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC7400m interfaceC7400m = list.get(i14);
            int loadingStrategy = interfaceC7400m.getLoadingStrategy();
            C7420w.Companion companion = C7420w.INSTANCE;
            if (C7420w.m31176e(loadingStrategy, companion.m31180b())) {
                synchronized (c7394j.cacheLock) {
                    try {
                        C7394j.Key key = new C7394j.Key(interfaceC7400m, interfaceC7397k0.getCacheKey());
                        C7394j.a aVar = (C7394j.a) c7394j.resultCache.m26505d(key);
                        if (aVar == null) {
                            aVar = (C7394j.a) c7394j.permanentCache.m26513b(key);
                        }
                        if (aVar != null) {
                            result = aVar.getResult();
                        } else {
                            Unit unit = Unit.f159932a;
                            try {
                                Object objMo31057b = interfaceC7397k0.mo31057b(interfaceC7400m);
                                C7394j.m31102f(c7394j, interfaceC7400m, interfaceC7397k0, objMo31057b, false, 8, null);
                                result = objMo31057b;
                            } catch (Exception e14) {
                                throw new IllegalStateException("Unable to load font " + interfaceC7400m, e14);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (result != null) {
                    return TuplesKt.m122991a(listM123533t, C7377a0.m31049a(typefaceRequest.getFontSynthesis(), result, interfaceC7400m, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
                throw new IllegalStateException("Unable to load font " + interfaceC7400m);
            }
            if (C7420w.m31176e(loadingStrategy, companion.m31181c())) {
                synchronized (c7394j.cacheLock) {
                    try {
                        C7394j.Key key2 = new C7394j.Key(interfaceC7400m, interfaceC7397k0.getCacheKey());
                        C7394j.a aVar2 = (C7394j.a) c7394j.resultCache.m26505d(key2);
                        if (aVar2 == null) {
                            aVar2 = (C7394j.a) c7394j.permanentCache.m26513b(key2);
                        }
                        if (aVar2 != null) {
                            result2 = aVar2.getResult();
                        } else {
                            Unit unit2 = Unit.f159932a;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM122974b = Result.m122974b(interfaceC7397k0.mo31057b(interfaceC7400m));
                            } catch (Throwable th5) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM122974b = Result.m122974b(ResultKt.m122983a(th5));
                            }
                            Object obj = Result.m122979g(objM122974b) ? null : objM122974b;
                            C7394j.m31102f(c7394j, interfaceC7400m, interfaceC7397k0, obj, false, 8, null);
                            result2 = obj;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (result2 != null) {
                    return TuplesKt.m122991a(listM123533t, C7377a0.m31049a(typefaceRequest.getFontSynthesis(), result2, interfaceC7400m, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
            } else {
                if (!C7420w.m31176e(loadingStrategy, companion.m31179a())) {
                    throw new IllegalStateException("Unknown font type " + interfaceC7400m);
                }
                C7394j.a aVarM31103d = c7394j.m31103d(interfaceC7400m, interfaceC7397k0);
                if (aVarM31103d != null) {
                    if (!C7394j.a.m31110e(aVarM31103d.getResult()) && aVarM31103d.getResult() != null) {
                        return TuplesKt.m122991a(listM123533t, C7377a0.m31049a(typefaceRequest.getFontSynthesis(), aVarM31103d.getResult(), interfaceC7400m, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                    }
                } else if (listM123533t == null) {
                    listM123533t = C41063f.m123533t(interfaceC7400m);
                } else {
                    listM123533t.add(interfaceC7400m);
                }
            }
        }
        return TuplesKt.m122991a(listM123533t, function1.invoke(typefaceRequest));
    }
}
