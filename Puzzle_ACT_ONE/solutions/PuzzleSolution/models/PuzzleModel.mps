<?xml version="1.0" encoding="UTF-8"?>
<model ref="r:bc82e00b-46d1-4309-80a8-dda2207122b1(PuzzleModel)">
  <persistence version="9" />
  <languages>
    <use id="b4fcd96f-fa06-46a4-9520-beaeb32aa9a1" name="ActOne" version="0" />
  </languages>
  <imports>
    <import index="zaie" ref="r:2beb8917-7e4c-43c9-b7bd-08fe08e3aed6(ActOne.Predefined)" implicit="true" />
  </imports>
  <registry>
    <language id="ceab5195-25ea-4f22-9b92-103b95ca8c0c" name="jetbrains.mps.lang.core">
      <concept id="1169194658468" name="jetbrains.mps.lang.core.structure.INamedConcept" flags="ngI" index="TrEIO">
        <property id="1169194664001" name="name" index="TrG5h" />
      </concept>
    </language>
    <language id="b4fcd96f-fa06-46a4-9520-beaeb32aa9a1" name="ActOne">
      <concept id="8112596015367418118" name="ActOne.structure.Variables" flags="ng" index="26FcCh">
        <child id="8112596015367418119" name="declarations" index="26FcCg" />
        <child id="8112596015367418124" name="sort" index="26FcCr" />
      </concept>
      <concept id="5276604095072500071" name="ActOne.structure.VariableDeclaration" flags="ng" index="2a4bCg" />
      <concept id="5276604095072592121" name="ActOne.structure.Axiom" flags="ng" index="2a5yee">
        <child id="5276604095072592132" name="rightTerm" index="2a5y9N" />
        <child id="5276604095072592129" name="leftTerm" index="2a5y9Q" />
      </concept>
      <concept id="8445081754001449717" name="ActOne.structure.Sort" flags="ng" index="bklvD" />
      <concept id="8445081754001417286" name="ActOne.structure.Specification" flags="ng" index="bkt5q">
        <child id="8445081754001526283" name="sorts" index="blzGn" />
        <child id="6300386900480986014" name="variables" index="pRJcv" />
        <child id="6300386900480908542" name="axioms" index="pRMhZ" />
        <child id="6300386900480909287" name="operators" index="pRMtA" />
        <child id="6849908093511409942" name="actions" index="YRu88" />
        <child id="6816510776893429603" name="imports" index="3QKWGc" />
      </concept>
      <concept id="8445081754001646503" name="ActOne.structure.SortReference" flags="ng" index="bl5qV">
        <reference id="8445081754001646504" name="reference" index="bl5qO" />
      </concept>
      <concept id="6300386900481288729" name="ActOne.structure.OperatorReference" flags="ng" index="pQlao">
        <reference id="6300386900481288730" name="ref" index="pQlar" />
        <child id="7054597004572770024" name="parameters" index="EZGxL" />
      </concept>
      <concept id="6300386900480985806" name="ActOne.structure.Operator" flags="ng" index="pRJ9f">
        <property id="6300386900480985810" name="isConstructor" index="pRJ9j" />
        <child id="6300386900480985813" name="parameters" index="pRJ9k" />
        <child id="6300386900480985816" name="output" index="pRJ9p" />
      </concept>
      <concept id="6849908093511409885" name="ActOne.structure.Reduce" flags="ng" index="YRuf3">
        <property id="1955001717827324002" name="exhaustive" index="1lgsvm" />
        <property id="1955001717825840243" name="steps" index="1lq2J7" />
        <child id="6849908093511409912" name="termToReduce" index="YRufA" />
      </concept>
      <concept id="7333886121707328801" name="ActOne.structure.Let" flags="ng" index="1mjQuN">
        <child id="7333886121707328825" name="storeTerm" index="1mjQuF" />
      </concept>
      <concept id="7333886121707328804" name="ActOne.structure.LetReference" flags="ng" index="1mjQuQ">
        <reference id="7333886121707328805" name="reference" index="1mjQuR" />
      </concept>
      <concept id="7911722725550616649" name="ActOne.structure.VariableReference" flags="ng" index="3O66mJ">
        <reference id="7911722725550616650" name="variableRef" index="3O66mG" />
      </concept>
      <concept id="6816510776893429610" name="ActOne.structure.SpecificationReference" flags="ng" index="3QKWG5">
        <reference id="6816510776893429611" name="reference" index="3QKWG4" />
      </concept>
    </language>
  </registry>
  <node concept="bkt5q" id="5wEF59lkheC">
    <property role="TrG5h" value="PUZZLE" />
    <node concept="26FcCh" id="5wEF59lkhqw" role="pRJcv">
      <node concept="2a4bCg" id="5wEF59lkhqx" role="26FcCg">
        <property role="TrG5h" value="b1" />
      </node>
      <node concept="2a4bCg" id="5wEF59lkhqB" role="26FcCg">
        <property role="TrG5h" value="b2" />
      </node>
      <node concept="bl5qV" id="5wEF59lkhqy" role="26FcCr">
        <ref role="bl5qO" to="zaie:7zB5IrGSITC" resolve="Bool" />
      </node>
    </node>
    <node concept="2a5yee" id="5wEF59lkhoN" role="pRMhZ">
      <node concept="pQlao" id="5wEF59lkhoX" role="2a5y9Q">
        <ref role="pQlar" node="5wEF59lkheZ" resolve="correct" />
        <node concept="pQlao" id="5wEF59lkhp4" role="EZGxL">
          <ref role="pQlar" node="5wEF59lkheH" resolve="mkPuzzle" />
          <node concept="3O66mJ" id="5wEF59lkhqG" role="EZGxL">
            <ref role="3O66mG" node="5wEF59lkhqx" resolve="b1" />
          </node>
          <node concept="3O66mJ" id="5wEF59lkhtI" role="EZGxL">
            <ref role="3O66mG" node="5wEF59lkhqB" resolve="b2" />
          </node>
        </node>
      </node>
      <node concept="pQlao" id="5wEF59lkhvm" role="2a5y9N">
        <ref role="pQlar" to="zaie:34Rb5Oc3jx3" resolve="Equal" />
        <node concept="3O66mJ" id="5wEF59lkhx3" role="EZGxL">
          <ref role="3O66mG" node="5wEF59lkhqx" resolve="b1" />
        </node>
        <node concept="3O66mJ" id="5wEF59lkhxx" role="EZGxL">
          <ref role="3O66mG" node="5wEF59lkhqB" resolve="b2" />
        </node>
      </node>
    </node>
    <node concept="1mjQuN" id="5wEF59lkhfh" role="YRu88">
      <property role="TrG5h" value="puzzle1" />
      <node concept="pQlao" id="5wEF59lkhfo" role="1mjQuF">
        <ref role="pQlar" node="5wEF59lkheH" resolve="mkPuzzle" />
        <node concept="pQlao" id="5wEF59lkhft" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jw_" resolve="True" />
        </node>
        <node concept="pQlao" id="5wEF59lkhfP" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jw_" resolve="True" />
        </node>
      </node>
    </node>
    <node concept="1mjQuN" id="5wEF59lkhgh" role="YRu88">
      <property role="TrG5h" value="puzzle2" />
      <node concept="pQlao" id="5wEF59lkhgi" role="1mjQuF">
        <ref role="pQlar" node="5wEF59lkheH" resolve="mkPuzzle" />
        <node concept="pQlao" id="5wEF59lkhzr" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jwF" resolve="False" />
        </node>
        <node concept="pQlao" id="5wEF59lkhgk" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jw_" resolve="True" />
        </node>
      </node>
    </node>
    <node concept="1mjQuN" id="5wEF59lkhgC" role="YRu88">
      <property role="TrG5h" value="puzzle3" />
      <node concept="pQlao" id="5wEF59lkhgD" role="1mjQuF">
        <ref role="pQlar" node="5wEF59lkheH" resolve="mkPuzzle" />
        <node concept="pQlao" id="5wEF59lkhgE" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jw_" resolve="True" />
        </node>
        <node concept="pQlao" id="5wEF59lkhDf" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jwF" resolve="False" />
        </node>
      </node>
    </node>
    <node concept="1mjQuN" id="5wEF59lkhh3" role="YRu88">
      <property role="TrG5h" value="puzzle4" />
      <node concept="pQlao" id="5wEF59lkhh4" role="1mjQuF">
        <ref role="pQlar" node="5wEF59lkheH" resolve="mkPuzzle" />
        <node concept="pQlao" id="5wEF59lkh_n" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jwF" resolve="False" />
        </node>
        <node concept="pQlao" id="5wEF59lkhBj" role="EZGxL">
          <ref role="pQlar" to="zaie:34Rb5Oc3jwF" resolve="False" />
        </node>
      </node>
    </node>
    <node concept="YRuf3" id="5wEF59lkhhy" role="YRu88">
      <property role="1lq2J7" value="100" />
      <property role="1lgsvm" value="true" />
      <node concept="pQlao" id="5wEF59lkhhV" role="YRufA">
        <ref role="pQlar" node="5wEF59lkheZ" resolve="correct" />
        <node concept="1mjQuQ" id="5wEF59lkhi2" role="EZGxL">
          <ref role="1mjQuR" node="5wEF59lkhfh" resolve="puzzle1" />
        </node>
      </node>
    </node>
    <node concept="YRuf3" id="5wEF59lkhiz" role="YRu88">
      <property role="1lq2J7" value="0" />
      <property role="1lgsvm" value="true" />
      <node concept="pQlao" id="5wEF59lkhi$" role="YRufA">
        <ref role="pQlar" node="5wEF59lkheZ" resolve="correct" />
        <node concept="1mjQuQ" id="5wEF59lkhkI" role="EZGxL">
          <ref role="1mjQuR" node="5wEF59lkhgh" resolve="puzzle2" />
        </node>
      </node>
    </node>
    <node concept="YRuf3" id="5wEF59lkhj5" role="YRu88">
      <property role="1lq2J7" value="0" />
      <property role="1lgsvm" value="true" />
      <node concept="pQlao" id="5wEF59lkhj6" role="YRufA">
        <ref role="pQlar" node="5wEF59lkheZ" resolve="correct" />
        <node concept="1mjQuQ" id="5wEF59lkhm5" role="EZGxL">
          <ref role="1mjQuR" node="5wEF59lkhgC" resolve="puzzle3" />
        </node>
      </node>
    </node>
    <node concept="YRuf3" id="5wEF59lkhjE" role="YRu88">
      <property role="1lq2J7" value="0" />
      <property role="1lgsvm" value="true" />
      <node concept="pQlao" id="5wEF59lkhjF" role="YRufA">
        <ref role="pQlar" node="5wEF59lkheZ" resolve="correct" />
        <node concept="1mjQuQ" id="5wEF59lkhns" role="EZGxL">
          <ref role="1mjQuR" node="5wEF59lkhh3" resolve="puzzle4" />
        </node>
      </node>
    </node>
    <node concept="pRJ9f" id="5wEF59lkheH" role="pRMtA">
      <property role="pRJ9j" value="true" />
      <property role="TrG5h" value="mkPuzzle" />
      <node concept="bl5qV" id="5wEF59lkheM" role="pRJ9k">
        <ref role="bl5qO" to="zaie:7zB5IrGSITC" resolve="Bool" />
      </node>
      <node concept="bl5qV" id="5wEF59lkheR" role="pRJ9k">
        <ref role="bl5qO" to="zaie:7zB5IrGSITC" resolve="Bool" />
      </node>
      <node concept="bl5qV" id="5wEF59lkheI" role="pRJ9p">
        <ref role="bl5qO" node="5wEF59lkheF" resolve="Puzzle" />
      </node>
    </node>
    <node concept="pRJ9f" id="5wEF59lkheZ" role="pRMtA">
      <property role="TrG5h" value="correct" />
      <node concept="bl5qV" id="5wEF59lkhf8" role="pRJ9k">
        <ref role="bl5qO" node="5wEF59lkheF" resolve="Puzzle" />
      </node>
      <node concept="bl5qV" id="5wEF59lkhf0" role="pRJ9p">
        <ref role="bl5qO" to="zaie:7zB5IrGSITC" resolve="Bool" />
      </node>
    </node>
    <node concept="bklvD" id="5wEF59lkheF" role="blzGn">
      <property role="TrG5h" value="Puzzle" />
    </node>
    <node concept="3QKWG5" id="5wEF59lkheD" role="3QKWGc">
      <ref role="3QKWG4" to="zaie:7zB5IrGSITB" resolve="BOOLEAN" />
    </node>
  </node>
</model>

