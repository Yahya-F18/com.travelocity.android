package nm3;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import nm3.AbstractC55507l0;
import nm3.AbstractC55519p0;
import nm3.C55516o0;

/* compiled from: CollectCollectors.java */
/* renamed from: nm3.v */
/* loaded from: classes10.dex */
public final class C55536v {

    /* renamed from: a */
    public static final Collector<Object, ?, AbstractC55507l0<Object>> f219821a = Collector.of(new Supplier() { // from class: nm3.j
        @Override // java.util.function.Supplier
        public final Object get() {
            return AbstractC55507l0.m172898s();
        }
    }, new BiConsumer() { // from class: nm3.o
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((AbstractC55507l0.a) obj).mo172869a(obj2);
        }
    }, new BinaryOperator() { // from class: nm3.p
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((AbstractC55507l0.a) obj).m172911l((AbstractC55507l0.a) obj2);
        }
    }, new Function() { // from class: nm3.q
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((AbstractC55507l0.a) obj).m172910k();
        }
    }, new Collector.Characteristics[0]);

    /* renamed from: b */
    public static final Collector<Object, ?, AbstractC55519p0<Object>> f219822b = Collector.of(new Supplier() { // from class: nm3.r
        @Override // java.util.function.Supplier
        public final Object get() {
            return AbstractC55519p0.m172979s();
        }
    }, new BiConsumer() { // from class: nm3.s
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((AbstractC55519p0.a) obj).mo172869a(obj2);
        }
    }, new BinaryOperator() { // from class: nm3.t
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((AbstractC55519p0.a) obj).mo172991m((AbstractC55519p0.a) obj2);
        }
    }, new Function() { // from class: nm3.u
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((AbstractC55519p0.a) obj).mo172990l();
        }
    }, new Collector.Characteristics[0]);

    /* renamed from: c */
    public static final Collector<C55505k1<Comparable<?>>, ?, C55516o0<Comparable<?>>> f219823c = Collector.of(new Supplier() { // from class: nm3.k
        @Override // java.util.function.Supplier
        public final Object get() {
            return C55516o0.m172953d();
        }
    }, new BiConsumer() { // from class: nm3.l
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((C55516o0.a) obj).m172956a((C55505k1) obj2);
        }
    }, new BinaryOperator() { // from class: nm3.m
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((C55516o0.a) obj).m172959d((C55516o0.a) obj2);
        }
    }, new Function() { // from class: nm3.n
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((C55516o0.a) obj).m172958c();
        }
    }, new Collector.Characteristics[0]);

    /* renamed from: a */
    public static <E> Collector<E, ?, AbstractC55507l0<E>> m173070a() {
        return (Collector<E, ?, AbstractC55507l0<E>>) f219821a;
    }
}
